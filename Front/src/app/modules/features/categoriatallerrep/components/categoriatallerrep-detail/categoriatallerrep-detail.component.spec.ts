import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerrepDetailComponent } from './categoriatallerrep-detail.component';

describe('CategoriatallerrepDetailComponent', () => {
  let component: CategoriatallerrepDetailComponent;
  let fixture: ComponentFixture<CategoriatallerrepDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerrepDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerrepDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
