import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ArchivoDetailComponent } from './archivo-detail.component';

describe('ArchivoDetailComponent', () => {
  let component: ArchivoDetailComponent;
  let fixture: ComponentFixture<ArchivoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ArchivoDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ArchivoDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
