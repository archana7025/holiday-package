import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RemoveActivitiesComponent } from './remove-activities.component';

describe('RemoveActivitiesComponent', () => {
  let component: RemoveActivitiesComponent;
  let fixture: ComponentFixture<RemoveActivitiesComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ RemoveActivitiesComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RemoveActivitiesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
