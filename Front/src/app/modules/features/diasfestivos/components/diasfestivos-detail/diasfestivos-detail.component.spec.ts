import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DiasfestivosDetailComponent } from './diasfestivos-detail.component';

describe('DiasfestivosDetailComponent', () => {
  let component: DiasfestivosDetailComponent;
  let fixture: ComponentFixture<DiasfestivosDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DiasfestivosDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DiasfestivosDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
