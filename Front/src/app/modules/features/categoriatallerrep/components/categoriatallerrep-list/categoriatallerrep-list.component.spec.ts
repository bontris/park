import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerrepListComponent } from './categoriatallerrep-list.component';

describe('CategoriatallerrepListComponent', () => {
  let component: CategoriatallerrepListComponent;
  let fixture: ComponentFixture<CategoriatallerrepListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerrepListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerrepListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
