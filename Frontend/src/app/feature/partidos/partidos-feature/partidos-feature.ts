import { Component, OnDestroy, OnInit, ChangeDetectorRef, NgZone } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { Partido } from '../../../shared/models/partido.model';
import { PartidoService } from '../../../shared/service/partido.service';
import { Subject, takeUntil } from 'rxjs';
import { RefreshService } from '../../../core/services/refresh.service';

@Component({
  selector: 'app-partidos-feature',
  standalone: false,
  templateUrl: './partidos-feature.html',
  styleUrl: './partidos-feature.scss',
})
export class PartidosFeature implements OnInit, OnDestroy {
  partidos: Partido[] = [];
  form: FormGroup;
  editandoId: number | null = null;
  mensaje = '';
  error = '';
  private destroy$ = new Subject<void>();

  constructor(
    private fb: FormBuilder,
    private partidoService: PartidoService,
    private refreshService: RefreshService,
    private cdr: ChangeDetectorRef,
    private zone: NgZone
  ) {
    this.form = this.fb.group({
      nombre: ['', Validators.required],
      siglas: ['', Validators.required],
      descripcion: ['', Validators.required],
      activo: [true]
    });
  }

  ngOnInit(): void {
    this.zone.run(() => this.cargar());

    this.refreshService.refresh$
      .pipe(takeUntil(this.destroy$))
      .subscribe(() => this.zone.run(() => this.cargar()));
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  cargar(): void {
    this.partidoService.getAll().subscribe({
      next: p => {
        this.zone.run(() => {
          this.partidos = p;
          this.cdr.detectChanges();
        });
      },
      error: () => this.error = 'Error al cargar partidos'
    });
  }

  guardar(): void {
    if (this.form.invalid) return;
    const partido = this.form.value;
    if (this.editandoId) {
      this.partidoService.update(this.editandoId, partido).subscribe({
        next: () => {
          this.zone.run(() => {
            this.mensaje = 'Partido actualizado';
            this.error = '';
            this.resetForm();
            this.cargar();
            this.refreshService.trigger();
            this.cdr.detectChanges();
          });
        },
        error: (err) => this.error = err.error?.message || 'Error al actualizar'
      });
    } else {
      this.partidoService.create(partido).subscribe({
        next: () => {
          this.zone.run(() => {
            this.mensaje = 'Partido creado';
            this.error = '';
            this.resetForm();
            this.cargar();
            this.refreshService.trigger();
            this.cdr.detectChanges();
          });
        },
        error: (err) => this.error = err.error?.message || 'Error al crear'
      });
    }
  }

  editar(p: Partido): void {
    this.editandoId = p.id!;
    this.mensaje = '';
    this.error = '';
    this.form.patchValue(p);
    this.cdr.detectChanges();
  }

  eliminar(id: number): void {
    if (!confirm('¿Eliminar este partido?')) return;
    this.partidoService.delete(id).subscribe({
      next: () => {
        this.zone.run(() => {
          this.mensaje = 'Partido eliminado';
          this.error = '';
          this.cargar();
          this.refreshService.trigger();
          this.cdr.detectChanges();
        });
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
