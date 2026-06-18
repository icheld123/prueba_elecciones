import { Component, OnInit,ChangeDetectorRef  } from '@angular/core';
import { Candidato } from '../../../shared/models/candidato.model';
import { VotoPartido } from '../../../shared/models/voto-partido.model';
import { CandidatoService } from '../../../shared/service/candidato.service';
import { VotoService } from '../../../shared/service/voto.service';
import { Subject, takeUntil } from 'rxjs';
import { RefreshService } from '../../../core/services/refresh.service';

interface CandidatoConteo {
  candidato: Candidato;
  conteo: number;
}

@Component({
  selector: 'app-votos-resumen',
  standalone: false,
  templateUrl: './votos-resumen.html',
  styleUrl: './votos-resumen.scss',
})
export class VotosResumen implements OnInit {
  totalVotos = 0;
  votosPorPartido: VotoPartido[] = [];
  votosPorCandidato: CandidatoConteo[] = [];
  cargando = true;

  private destroy$ = new Subject<void>();

  constructor(
    private votoService: VotoService,
    private candidatoService: CandidatoService,
    private refreshService: RefreshService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarDatos();

    this.refreshService.refresh$
      .pipe(takeUntil(this.destroy$))
      .subscribe(() => this.cargarDatos());
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  cargarDatos(): void {
    this.cargando = true;
    this.votosPorCandidato = [];

    this.votoService.countTotal().subscribe(t => {
      this.totalVotos = t;
      this.cdr.detectChanges();
      console.log('Total votos:', t);
    });

    this.votoService.countByPartido().subscribe(p => {
      this.votosPorPartido = p;
      this.cdr.detectChanges();
    });

    this.candidatoService.getAll().subscribe(candidatos => {
      const activos = candidatos.filter(c => c.activo);
      let pendientes = activos.length;
      if (pendientes === 0) { this.cargando = false; this.cdr.detectChanges(); return; }
      activos.forEach(c => {
        this.votoService.countByCandidato(c.id!).subscribe(conteo => {
          this.votosPorCandidato.push({ candidato: c, conteo });
          pendientes--;
          if (pendientes === 0) {
            this.votosPorCandidato.sort((a, b) => b.conteo - a.conteo);
            this.cargando = false;
            this.cdr.detectChanges();
          }
        });
      });
    });
  }
}
