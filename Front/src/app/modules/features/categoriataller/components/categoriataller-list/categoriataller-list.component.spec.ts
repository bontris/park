import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerListComponent } from './categoriataller-list.component';

describe('CategoriatallerListComponent', () => {
  let component: CategoriatallerListComponent;
  let fixture: ComponentFixture<CategoriatallerListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
