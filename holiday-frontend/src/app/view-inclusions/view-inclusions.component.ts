import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HolidayService } from '../holiday.service';

@Component({
  selector: 'app-view-inclusions',
  templateUrl: './view-inclusions.component.html',
  styleUrls: ['./view-inclusions.component.css']
})
export class ViewInclusionsComponent implements OnInit {
  packageId: number = 0;
  inclusions = '';
  isLoading = false;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private holidayService: HolidayService
  ) {}

  ngOnInit(): void {
    this.packageId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadInclusions();
  }

  loadInclusions(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.holidayService.viewInclusions(this.packageId).subscribe({
      next: (data) => {
        this.inclusions = data;
        this.isLoading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load inclusions';
        this.isLoading = false;
        console.error('Error:', error);
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/search']);
  }
}
