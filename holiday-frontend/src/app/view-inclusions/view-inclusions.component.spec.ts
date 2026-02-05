import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ViewInclusionsComponent } from './view-inclusions.component';

describe('ViewInclusionsComponent', () => {
  let component: ViewInclusionsComponent;
  let fixture: ComponentFixture<ViewInclusionsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ViewInclusionsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ViewInclusionsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
