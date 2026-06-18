import { Component, OnDestroy, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { Candidato } from '../../../shared/models/candidato.model';
import { Partido } from '../../../shared/models/partido.model';
import { CandidatoService } from '../../../shared/service/candidato.service';
import { PartidoService } from '../../../shared/service/partido.service';
import { Subject, takeUntil } from 'rxjs';
import { RefreshService } from '../../../core/services/refresh.service';

@Component({
  selector: 'app-candidatos-feature',
  standalone: false,
  templateUrl: './candidatos-feature.html',
  styleUrl: './candidatos-feature.scss',
})
export class CandidatosFeature implements OnInit, OnDestroy {
  candidatos: Candidato[] = [];
  partidos: Partido[] = [];
  form: FormGroup;
  editandoId: number | null = null;
  mensaje = '';
  error = '';
  private destroy$ = new Subject<void>();

  constructor(
    private fb: FormBuilder,
    private candidatoService: CandidatoService,
    private partidoService: PartidoService,
    private refreshService: RefreshService,
    private cdr: ChangeDetectorRef
  ) {
    this.form = this.fb.group({
      nombre: ['', Validators.required],
      apellido: ['', Validators.required],
      documento: ['', Validators.required],
      partido: [null, Validators.required],
      cargo: [null, Validators.required],
      ubicacion: [null, Validators.required],
      activo: [true]
    });
  }

  ngOnInit(): void {
    this.cargar();
    this.partidoService.getAll().subscribe(p => {
      this.partidos = p;
      this.cdr.detectChanges();
    });

    this.refreshService.refresh$
      .pipe(takeUntil(this.destroy$))
      .subscribe(() => this.cargar());
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  cargar(): void {
    this.candidatoService.getAll().subscribe({
      next: c => {
        this.candidatos = c;
        this.cdr.detectChanges();
      },
      error: () => this.error = 'Error al cargar candidatos'
    });
  }

  guardar(): void {
    if (this.form.invalid) return;
    const candidato = this.form.value;
    if (this.editandoId) {
      this.candidatoService.update(this.editandoId, candidato).subscribe({
        next: () => {
          this.mensaje = 'Candidato actualizado';
          this.error = '';
          this.resetForm();
          this.cargar();
          this.refreshService.trigger();
          this.cdr.detectChanges();
        },
        error: (err) => this.error = err.error?.message || 'Error al actualizar'
      });
    } else {
      this.candidatoService.create(candidato).subscribe({
        next: () => {
          this.mensaje = 'Candidato creado';
          this.error = '';
          this.resetForm();
          this.cargar();
          this.refreshService.trigger();
        },
        error: (err) => this.error = err.error?.message || 'Error al crear'
      });
    }
  }

  editar(c: Candidato): void {
    this.editandoId = c.id!;
    this.mensaje = '';
    this.error = '';
    this.form.patchValue(c);
  }

  eliminar(id: number): void {
    if (!confirm('¿Eliminar este candidato?')) return;
    this.candidatoService.delete(id).subscribe({
      next: () => {
        this.mensaje = 'Candidato eliminado';
        this.error = '';
        this.cargar();
        this.refreshService.trigger();
        this.cdr.detectChanges();
      },
      error: (err) => this.error = err.error?.message || 'Error al eliminar'
    });
  }

  resetForm(): void {
    this.form.reset({ activo: true });
    this.editandoId = null;
    this.error = '';
  }
}
