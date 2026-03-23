import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CategoriatallerrepFormComponent } from './categoriatallerrep-form.component';

describe('CategoriatallerrepFormComponent', () => {
  let component: CategoriatallerrepFormComponent;
  let fixture: ComponentFixture<CategoriatallerrepFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CategoriatallerrepFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CategoriatallerrepFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
