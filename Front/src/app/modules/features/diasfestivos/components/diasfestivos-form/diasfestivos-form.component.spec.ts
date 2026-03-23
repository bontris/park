import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DiasfestivosFormComponent } from './diasfestivos-form.component';

describe('DiasfestivosFormComponent', () => {
  let component: DiasfestivosFormComponent;
  let fixture: ComponentFixture<DiasfestivosFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DiasfestivosFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DiasfestivosFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
