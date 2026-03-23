import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TipovehiculoListComponent } from './tipovehiculo-list.component';

describe('TipovehiculoListComponent', () => {
  let component: TipovehiculoListComponent;
  let fixture: ComponentFixture<TipovehiculoListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TipovehiculoListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TipovehiculoListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
