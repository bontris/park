import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerDetailComponent } from './categoriataller-detail.component';

describe('CategoriatallerDetailComponent', () => {
  let component: CategoriatallerDetailComponent;
  let fixture: ComponentFixture<CategoriatallerDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
