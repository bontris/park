import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ServiciosDialogComponent } from './servicios-dialog.component';

describe('ServiciosDialogComponent', () => {
  let component: ServiciosDialogComponent;
  let fixture: ComponentFixture<ServiciosDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ServiciosDialogComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ServiciosDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
