import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CamaraOtDialogComponent } from './camara-ot-dialog.component';

describe('CamaraOtDialogComponent', () => {
  let component: CamaraOtDialogComponent;
  let fixture: ComponentFixture<CamaraOtDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CamaraOtDialogComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CamaraOtDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
