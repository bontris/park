import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SubsistemaDetailComponent } from './subsistema-detail.component';

describe('SubsistemaDetailComponent', () => {
  let component: SubsistemaDetailComponent;
  let fixture: ComponentFixture<SubsistemaDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SubsistemaDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(SubsistemaDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
