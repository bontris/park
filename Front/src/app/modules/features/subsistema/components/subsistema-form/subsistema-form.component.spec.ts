import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SubsistemaFormComponent } from './subsistema-form.component';

describe('SubsistemaFormComponent', () => {
  let component: SubsistemaFormComponent;
  let fixture: ComponentFixture<SubsistemaFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SubsistemaFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(SubsistemaFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
