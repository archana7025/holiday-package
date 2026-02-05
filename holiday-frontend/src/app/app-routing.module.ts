import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { SearchPackagesComponent } from './search-packages/search-packages.component';
import { ViewInclusionsComponent } from './view-inclusions/view-inclusions.component';
import { RemoveActivitiesComponent } from './remove-activities/remove-activities.component';
import { DownloadBrochureComponent } from './download-brochure/download-brochure.component';

const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'search', component: SearchPackagesComponent },
  { path: 'view-inclusions/:id', component: ViewInclusionsComponent },
  { path: 'remove-activities/:id', component: RemoveActivitiesComponent },
  { path: 'download-brochure/:id', component: DownloadBrochureComponent },
  { path: '**', redirectTo: '/login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
