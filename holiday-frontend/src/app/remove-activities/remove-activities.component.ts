import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HolidayService, HolidayPackage } from '../holiday.service';

@Component({
  selector: 'app-remove-activities',
  templateUrl: './remove-activities.component.html',
  styleUrls: ['./remove-activities.component.css']
})
export class RemoveActivitiesComponent implements OnInit {
  packageId: number = 0;
  package: HolidayPackage | null = null;
  activities: string[] = [];
  selectedActivity = '';
  isLoading = false;
  isRemoving = false;
  errorMessage = '';
  successMessage = '';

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
        if (this.package) {
          this.activities = this.holidayService.getActivitiesArray(this.package.activities);
          if (this.activities.length > 0) {
            this.selectedActivity = this.activities[0];
          }
        } else {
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

  removeActivity(): void {
    if (!this.selectedActivity) {
      this.errorMessage = 'Please select an activity to remove';
      return;
    }

    this.isRemoving = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.holidayService.removeActivity(this.packageId, this.selectedActivity).subscribe({
      next: (updatedPackage) => {
        this.package = updatedPackage;
        this.activities = this.holidayService.getActivitiesArray(updatedPackage.activities);
        this.successMessage = `Activity "${this.selectedActivity}" removed successfully!`;
        
        if (this.activities.length > 0) {
          this.selectedActivity = this.activities[0];
        } else {
          this.selectedActivity = '';
        }
        
        this.isRemoving = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to remove activity';
        this.isRemoving = false;
        console.error('Error:', error);
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/search']);
  }
}
