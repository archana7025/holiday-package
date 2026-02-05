import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HolidayService } from './holiday.service';
import { LoginComponent } from './login/login.component';
import { SearchPackagesComponent } from './search-packages/search-packages.component';
import { ViewInclusionsComponent } from './view-inclusions/view-inclusions.component';
import { RemoveActivitiesComponent } from './remove-activities/remove-activities.component';
import { DownloadBrochureComponent } from './download-brochure/download-brochure.component';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    SearchPackagesComponent,
    ViewInclusionsComponent,
    RemoveActivitiesComponent,
    DownloadBrochureComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [HolidayService],
  bootstrap: [AppComponent]
})
export class AppModule { }
