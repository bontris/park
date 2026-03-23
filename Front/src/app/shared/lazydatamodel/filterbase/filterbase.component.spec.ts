import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { MatInputModule } from "@angular/material/input";

import { FilterbaseComponent } from './filterbase.component';

describe('FilterbaseComponent', () => {
  let component: FilterbaseComponent;
  let fixture: ComponentFixture<FilterbaseComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ FilterbaseComponent ],
      imports: [ MatInputModule ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FilterbaseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
