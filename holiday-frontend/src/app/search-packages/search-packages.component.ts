import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { HolidayService, HolidayPackage } from '../holiday.service';

@Component({
  selector: 'app-search-packages',
  templateUrl: './search-packages.component.html',
  styleUrls: ['./search-packages.component.css']
})
export class SearchPackagesComponent implements OnInit {
  packages: HolidayPackage[] = [];
  searchQuery = '';
  isLoading = false;
  errorMessage = '';

  constructor(
    private holidayService: HolidayService,
    private router: Router
  ) {}

  ngOnInit(): void {
    console.log('🚀 Component initialized');
    this.loadPackages();
  }

  loadPackages(query?: string): void {
    console.log('📦 loadPackages called with query:', query);
    this.isLoading = true;
    this.errorMessage = '';
    
    // Only pass query if it's not empty
    const searchQuery = query && query.trim() !== '' ? query : undefined;
    console.log('🔍 Actual search query being sent:', searchQuery);
    
    this.holidayService.searchPackages(searchQuery).subscribe({
      next: (data) => {
        console.log('✅ Packages received:', data);
        this.packages = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('❌ Error loading packages:', error);
        console.error('Status:', error.status);
        console.error('Message:', error.message);
        this.errorMessage = 'Failed to load packages';
        this.isLoading = false;
      }
    });
  }

  onSearch(): void {
    console.log('🔎 Search button clicked!');
    console.log('📝 Current searchQuery value:', this.searchQuery);
    
    // Trim the search query and pass it
    const trimmedQuery = this.searchQuery.trim();
    console.log('✂️ Trimmed query:', trimmedQuery);
    
    this.loadPackages(trimmedQuery || undefined);
  }

  clearSearch(): void {
    console.log('🧹 Clear button clicked');
    this.searchQuery = '';
    this.loadPackages();
  }

  viewInclusions(packageId: number): void {
    this.router.navigate(['/view-inclusions', packageId]);
  }

  removeActivities(packageId: number): void {
    this.router.navigate(['/remove-activities', packageId]);
  }

  downloadBrochure(packageId: number): void {
    this.router.navigate(['/download-brochure', packageId]);
  }

  getActivities(pkg: HolidayPackage): string[] {
    return this.holidayService.getActivitiesArray(pkg.activities);
  }

  getInclusions(pkg: HolidayPackage): string[] {
    return this.holidayService.getInclusionsArray(pkg.inclusions);
  }

  logout(): void {
    localStorage.removeItem('jwtToken');
    this.router.navigate(['/login']);
  }
}