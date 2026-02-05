import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HolidayService, HolidayPackage } from '../holiday.service';
import { saveAs } from 'file-saver';

@Component({
  selector: 'app-download-brochure',
  templateUrl: './download-brochure.component.html',
  styleUrls: ['./download-brochure.component.css']
})
export class DownloadBrochureComponent implements OnInit {
  packageId: number = 0;
  package: HolidayPackage | null = null;
  isLoading = false;
  isDownloading = false;
  errorMessage = '';
  downloadSuccess = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private holidayService: HolidayService
  ) {}

  ngOnInit(): void {
    this.packageId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadPackage();
  }

  loadPackage(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.holidayService.searchPackages().subscribe({
      next: (packages) => {
        this.package = packages.find(p => p.id === this.packageId) || null;
        if (!this.package) {
          this.errorMessage = 'Package not found';
        }
        this.isLoading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load package';
        this.isLoading = false;
        console.error('Error:', error);
      }
    });
  }

  downloadBrochure(): void {
    this.isDownloading = true;
    this.errorMessage = '';
    this.downloadSuccess = false;

    this.holidayService.downloadBrochure(this.packageId).subscribe({
      next: (blob) => {
        const fileName = `${this.package?.name.replace(/\s+/g, '-')}-brochure.pdf`;
        saveAs(blob, fileName);
        this.downloadSuccess = true;
        this.isDownloading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to download brochure';
        this.isDownloading = false;
        console.error('Error:', error);
      }
    });
  }

  getActivities(): string[] {
    return this.package ? this.holidayService.getActivitiesArray(this.package.activities) : [];
  }

  getInclusions(): string[] {
    return this.package ? this.holidayService.getInclusionsArray(this.package.inclusions) : [];
  }

  goBack(): void {
    this.router.navigate(['/search']);
  }
}
