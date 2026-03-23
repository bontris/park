import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RepuestosDialogComponent } from './repuestos-dialog.component';

describe('RepuestosDialogComponent', () => {
  let component: RepuestosDialogComponent;
  let fixture: ComponentFixture<RepuestosDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ RepuestosDialogComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(RepuestosDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
