export interface Candidato {
  id?: number;
  nombre: string;
  apellido: string;
  documento: string;
  partido: number;
  cargo: number;
  ubicacion: number;
  activo: boolean;
}