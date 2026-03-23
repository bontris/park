import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerFormComponent } from './categoriataller-form.component';

describe('CategoriatallerFormComponent', () => {
  let component: CategoriatallerFormComponent;
  let fixture: ComponentFixture<CategoriatallerFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
