# Holiday Packages Frontend - Angular Application

Complete Angular frontend application for the Holiday Packages backend system with separate components for each feature.

## Project Structure

```
holiday-frontend/
├── src/
│   ├── app/
│   │   ├── login/                      # Login component
│   │   │   ├── login.component.ts
│   │   │   ├── login.component.html
│   │   │   ├── login.component.css
│   │   │   └── login.component.spec.ts
│   │   ├── search-packages/            # Search packages component
│   │   │   ├── search-packages.component.ts
│   │   │   ├── search-packages.component.html
│   │   │   ├── search-packages.component.css
│   │   │   └── search-packages.component.spec.ts
│   │   ├── view-inclusions/            # View inclusions component
│   │   │   ├── view-inclusions.component.ts
│   │   │   ├── view-inclusions.component.html
│   │   │   ├── view-inclusions.component.css
│   │   │   └── view-inclusions.component.spec.ts
│   │   ├── remove-activities/          # Remove activities component
│   │   │   ├── remove-activities.component.ts
│   │   │   ├── remove-activities.component.html
│   │   │   ├── remove-activities.component.css
│   │   │   └── remove-activities.component.spec.ts
│   │   ├── download-brochure/          # Download brochure component
│   │   │   ├── download-brochure.component.ts
│   │   │   ├── download-brochure.component.html
│   │   │   ├── download-brochure.component.css
│   │   │   └── download-brochure.component.spec.ts
│   │   ├── app.component.ts            # Root component
│   │   ├── app.component.html
│   │   ├── app.component.css
│   │   ├── app.component.spec.ts
│   │   ├── app.module.ts               # Main module (imports all components)
│   │   ├── app-routing.module.ts       # Routing configuration
│   │   └── holiday.service.ts          # Service with all API calls
│   ├── assets/                         # Static assets
│   ├── environments/
│   │   ├── environment.ts
│   │   └── environment.prod.ts
│   ├── index.html
│   ├── main.ts
│   ├── polyfills.ts
│   └── styles.css                      # Global styles
├── angular.json
├── package.json
├── tsconfig.json
├── tsconfig.app.json
└── tsconfig.spec.json
```

## Features

### 1. Login Component (`/login`)
- JWT token-based authentication
- Form validation
- Error handling
- Auto-redirect after successful login
- Credentials: admin/admin

### 2. Search Packages Component (`/search`)
- Display all holiday packages
- Search by name, description, or activities
- Card-based layout with package details
- Navigation to other features
- Logout functionality

### 3. View Inclusions Component (`/view-inclusions/:id`)
- Display detailed package inclusions
- Clean, readable format
- Back navigation

### 4. Remove Activities Component (`/remove-activities/:id`)
- Select and remove activities from packages
- Dropdown selection
- Real-time updates
- Success/error notifications

### 5. Download Brochure Component (`/download-brochure/:id`)
- Download PDF brochures
- Package preview
- File-saver integration
- Success notifications

## Installation

### Prerequisites
- Node.js 18+ 
- npm 9+
- Angular CLI 17+

### Setup Steps

1. **Install dependencies:**
```bash
npm install
```

2. **Install Angular CLI (if not installed):**
```bash
npm install -g @angular/cli@17
```

3. **Run the application:**
```bash
ng serve
```

4. **Access the app:**
Open browser to `http://localhost:4200`

## Configuration

### API URL Configuration
Edit `src/environments/environment.ts`:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'  // Change if needed
};
```

## Dependencies

### Core Dependencies
- `@angular/core` - Angular framework
- `@angular/forms` - Form handling
- `@angular/router` - Routing
- `@angular/common/http` - HTTP client
- `file-saver` - File download functionality
- `rxjs` - Reactive programming

### Dev Dependencies
- `@angular/cli` - Angular CLI
- `typescript` - TypeScript compiler
- `jasmine` & `karma` - Testing

## API Integration

The `HolidayService` handles all API calls:

### Login
```typescript
login(username: string, password: string): Observable<string>
```

### Search Packages
```typescript
searchPackages(query?: string): Observable<HolidayPackage[]>
```

### View Inclusions
```typescript
viewInclusions(id: number): Observable<string>
```

### Remove Activity
```typescript
removeActivity(id: number, activity: string): Observable<HolidayPackage>
```

### Download Brochure
```typescript
downloadBrochure(id: number): Observable<Blob>
```

## Routing Configuration

| Route | Component | Description |
|-------|-----------|-------------|
| `/` | Redirect to `/login` | Root redirect |
| `/login` | LoginComponent | User authentication |
| `/search` | SearchPackagesComponent | Package listing |
| `/view-inclusions/:id` | ViewInclusionsComponent | View package details |
| `/remove-activities/:id` | RemoveActivitiesComponent | Remove activities |
| `/download-brochure/:id` | DownloadBrochureComponent | Download brochure |

## Component Details

### LoginComponent
**Purpose:** User authentication  
**Features:**
- Form validation
- JWT token storage
- Error handling
- Auto-redirect

**Usage:**
```
Navigate to /login
Enter: admin/admin
Click Login
```

### SearchPackagesComponent
**Purpose:** Main package listing and search  
**Features:**
- Search functionality
- Package cards display
- Navigation to other features
- Logout button

**Key Methods:**
- `loadPackages()` - Load all packages
- `onSearch()` - Search packages
- `viewInclusions(id)` - Navigate to inclusions
- `removeActivities(id)` - Navigate to remove activities
- `downloadBrochure(id)` - Navigate to download

### ViewInclusionsComponent
**Purpose:** Display package inclusions  
**Features:**
- Formatted inclusions display
- Clean UI
- Back navigation

### RemoveActivitiesComponent
**Purpose:** Remove activities from packages  
**Features:**
- Activity selection dropdown
- Real-time package updates
- Success/error messages
- Activity list display

### DownloadBrochureComponent
**Purpose:** Download package brochures  
**Features:**
- Package preview
- PDF download
- file-saver integration
- Download confirmation

## Authentication Flow

1. User enters credentials on `/login`
2. Service calls `POST /api/auth/login`
3. JWT token received and stored in localStorage
4. User redirected to `/search`
5. Token automatically attached to all subsequent requests
6. Logout clears token and redirects to login

## Styling

### Design System
- **Primary Color:** #667eea (Purple gradient)
- **Success Color:** #4caf50 (Green)
- **Warning Color:** #ff9800 (Orange)
- **Danger Color:** #f44336 (Red)
- **Font:** System font stack

### Responsive Design
- Mobile-first approach
- Breakpoint: 768px
- Grid layouts adapt to screen size
- Touch-friendly buttons

## Development

### Generate New Component
```bash
ng generate component component-name
```

### Run Development Server
```bash
ng serve
```

### Run Tests
```bash
ng test
```

### Build for Production
```bash
ng build --configuration production
```

## Troubleshooting

### Port Already in Use
```bash
ng serve --port 4201
```

### CORS Errors
Ensure backend has CORS configured for `http://localhost:4200`

### Module Not Found
```bash
npm install
```

### Token Expired
Logout and login again to get new token

## Best Practices

1. **JWT Token Management**
   - Token stored in localStorage
   - Automatically attached to requests
   - Cleared on logout

2. **Error Handling**
   - All HTTP calls have error handlers
   - User-friendly error messages
   - Console logging for debugging

3. **Component Separation**
   - Each feature has its own component
   - Reusable service for API calls
   - Clear component responsibilities

4. **Routing**
   - Clean URLs with path parameters
   - Back navigation available
   - Fallback to login for unknown routes

## Production Deployment

1. **Build the application:**
```bash
ng build --configuration production
```

2. **Serve the dist folder:**
```bash
cd dist/holiday-frontend
npx http-server -p 8080
```

3. **Update API URL:**
Edit `src/environments/environment.prod.ts` before building

## Support

For issues:
1. Check browser console for errors
2. Verify backend is running
3. Check network tab for API calls
4. Review component logs

## License

MIT License
