import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { VotosPage } from './pages/votos/votos-page/votos-page';
import { GestionPage } from './pages/gestion/gestion-page/gestion-page';

const routes: Routes = [
  { path: '', redirectTo: 'votos', pathMatch: 'full' },
  { path: 'votos', component: VotosPage },
  { path: 'gestion', component: GestionPage }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
