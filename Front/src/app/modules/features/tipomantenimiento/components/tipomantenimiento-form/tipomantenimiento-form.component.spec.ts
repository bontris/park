import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TipomantenimientoFormComponent } from './tipomantenimiento-form.component';

describe('TipomantenimientoFormComponent', () => {
  let component: TipomantenimientoFormComponent;
  let fixture: ComponentFixture<TipomantenimientoFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TipomantenimientoFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TipomantenimientoFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
