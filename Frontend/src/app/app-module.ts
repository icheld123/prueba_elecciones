import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule, provideClientHydration } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { VotosPagina } from './feature/votos/votos-pagina/votos-pagina';
import { GestionPage } from './pages/gestion/gestion-page/gestion-page';
import { CandidatosFeature } from './feature/candidatos/candidatos-feature/candidatos-feature';
import { PartidosFeature } from './feature/partidos/partidos-feature/partidos-feature';
import { VotosPage } from './pages/votos/votos-page/votos-page';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { VotosResumen } from './feature/votos/votos-resumen/votos-resumen';

@NgModule({
  declarations: [
    App,
    VotosPagina,
    GestionPage,
    CandidatosFeature,
    PartidosFeature,
    VotosPage,
    VotosResumen,
  ],
  imports: [BrowserModule, AppRoutingModule, HttpClientModule, FormsModule, ReactiveFormsModule],
  providers: [provideBrowserGlobalErrorListeners(), provideClientHydration()],
  bootstrap: [App],
})
export class AppModule {}
