import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DiasfestivosListComponent } from './diasfestivos-list.component';

describe('DiasfestivosListComponent', () => {
  let component: DiasfestivosListComponent;
  let fixture: ComponentFixture<DiasfestivosListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DiasfestivosListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DiasfestivosListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
