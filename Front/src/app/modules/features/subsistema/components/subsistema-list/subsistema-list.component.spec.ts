import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SubsistemaListComponent } from './subsistema-list.component';

describe('SubsistemaListComponent', () => {
  let component: SubsistemaListComponent;
  let fixture: ComponentFixture<SubsistemaListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SubsistemaListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(SubsistemaListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
