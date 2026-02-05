import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HolidayService } from '../holiday.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  username = '';
  password = '';
  errorMessage = '';
  isLoading = false;

  constructor(
    private holidayService: HolidayService,
    private router: Router
  ) {}

  onLogin(): void {
    if (!this.username || !this.password) {
      this.errorMessage = 'Please enter username and password';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';

    this.holidayService.login(this.username, this.password).subscribe({
      next: (token: string) => {
        localStorage.setItem('jwtToken', token);
        this.isLoading = false;
        this.router.navigate(['/search']);
      },
      error: (error) => {
        this.isLoading = false;
        this.errorMessage = 'Invalid credentials. Try admin/admin';
        console.error('Login error:', error);
      }
    });
  }
}
