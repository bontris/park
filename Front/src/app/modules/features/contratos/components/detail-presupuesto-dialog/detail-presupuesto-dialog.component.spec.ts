import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetailPresupuestoDialogComponent } from './detail-presupuesto-dialog.component';

describe('DetailPresupuestoDialogComponent', () => {
  let component: DetailPresupuestoDialogComponent;
  let fixture: ComponentFixture<DetailPresupuestoDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DetailPresupuestoDialogComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DetailPresupuestoDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
