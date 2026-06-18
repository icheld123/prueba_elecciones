import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { Candidato } from '../../../shared/models/candidato.model';
import { CandidatoService } from '../../../shared/service/candidato.service';
import { VotoService } from '../../../shared/service/voto.service';

@Component({
  selector: 'app-votos-pagina',
  standalone: false,
  templateUrl: './votos-pagina.html',
  styleUrl: './votos-pagina.scss',
})
export class VotosPagina implements OnInit {
  form: FormGroup;
  candidatos: Candidato[] = [];
  mensaje = '';
  error = '';

  constructor(
    private fb: FormBuilder,
    private votoService: VotoService,
    private candidatoService: CandidatoService,
    private cdr: ChangeDetectorRef
  ) {
    this.form = this.fb.group({
      candidato: [null, Validators.required]
    });
  }

  ngOnInit(): void {
    this.candidatoService.getAll().subscribe(c => {
      this.candidatos = c.filter(c => c.activo);
      this.cdr.detectChanges();
    });
  }

  registrar(): void {
    if (this.form.invalid) return;
    this.votoService.registrar(this.form.value).subscribe({
      next: () => {
        this.mensaje = 'Voto registrado exitosamente';
        this.error = '';
        this.form.reset();
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = err.error?.message || 'Error al registrar el voto';
        this.mensaje = '';
        this.cdr.detectChanges();
      }
    });
  }
}
