import { BreakpointObserver, Breakpoints } from '@angular/cdk/layout';
import { Component, OnChanges, OnInit, SimpleChanges, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Firma } from 'app/shared/signature/models/signature.model';
import { BehaviorSubject } from 'rxjs';
import { first } from 'rxjs/operators';

@Component({
  selector: 'app-inspeccion-wizard',
  templateUrl: './inspeccion-wizard.component.html'
})
export class InspeccionWizardComponent implements OnInit {

  firma: Firma;
  isUploadSignature: boolean = false;

  private _mobile = new BehaviorSubject<boolean>(false);
  mobile$ = this._mobile.asObservable();

  datosVehiculoIniciaizacionForm: FormGroup;
  datosVehiculoForm: FormGroup;
  datosVehiculoSegundoForm: FormGroup;
  datosVehiculoTeceroForm: FormGroup;
  datosConductorForm: FormGroup;

  progresoDeOrdenTrabajo: number;
  placaList: any[] = [{ placa: 'ABC123' }, { placa: 'ABC124' }, { placa: 'ABC125' }];
  /** Placa seleccionado */
  placaSelectValue: any;
  constructor(
    private formBuilder: FormBuilder,
    private breakpointObserver: BreakpointObserver
  ) { 
    this.breakpointObserver.observe([
      Breakpoints.Handset,
      Breakpoints.HandsetPortrait,
      Breakpoints.HandsetLandscape
    ]).pipe(
        first()
      ).subscribe(result => {
        this._mobile.next(result.matches)
      })
  }

  ngOnInit(): void {
    this.createForm();
    this.progresoDeOrdenTrabajo = 60;
  }

  onSaveSignature(event: Firma): void {
    console.log('onSaveSignature', event);
    this.firma = event;
    if( this.firma && this.firma.dataURL ) {
        this.isUploadSignature = true;
        this.datosVehiculoIniciaizacionForm.get('firma').setValue(this.firma.dataURL);
    } else {
        this.isUploadSignature = false;
        this.datosVehiculoIniciaizacionForm.get('firma').setValue('');
    }
      

  }

  createForm(): void {
    
    this.datosVehiculoIniciaizacionForm = this.formBuilder.group({
      firma: ['', Validators.required],
      foto: ['', Validators.required],
    });

    //Primer formulario
    this.datosVehiculoForm = this.formBuilder.group({
      placa: ['', Validators.required],
      kilometraje: ['', Validators.required],
    });

    this.datosVehiculoSegundoForm = this.formBuilder.group({
      ejemplo1: ['', Validators.required],
      ejemplo2: ['', Validators.required],
      ejemplo3: ['', Validators.required],
      ejemplo4: ['', Validators.required],
      description: [''],
    });

    this.datosConductorForm = this.formBuilder.group({
      nombre: ['', Validators.required],
      apellido: ['', Validators.required],
      dni: ['', Validators.required],
      telefono: ['', Validators.required],
      email: ['', Validators.required],
    });

    this.datosVehiculoTeceroForm = this.formBuilder.group({
      placaVeh: [ 'dfg'],
      marca: [ '' ],
      modelo: [ '' ],
      color: [ '' ],
      anio: [ '' ],
      //Conductor
      nombreCond: [ '' ],
      apellidoCond: [ '' ],
      dniCond: [ '' ],
      telefonoCond: [ '' ],
      emailCond: [ '' ],
      //Orden de trabajo 
      numeroOt: [ '' ],
      fechaOt: [ '' ],
      horaOt: [ '' ],
      tipoOt: [ '' ],
      tipoServicio: [ '' ]
    });




  }

  onInspeccion() {
    let placa = this.datosVehiculoForm.get('placa').value;
    let kilometraje = this.datosVehiculoForm.get('kilometraje').value;
    let ejemplo1 = this.datosVehiculoSegundoForm.get('ejemplo1').value;
    let ejemplo2 = this.datosVehiculoSegundoForm.get('ejemplo2').value;
    let ejemplo3 = this.datosVehiculoSegundoForm.get('ejemplo3').value;
    let ejemplo4 = this.datosVehiculoSegundoForm.get('ejemplo4').value;
    let description = this.datosVehiculoSegundoForm.get('description').value;

    console.log('placa ' + placa);

    this.datosVehiculoTeceroForm.patchValue({ 
      placaVeh : placa.placa,
      // ejemplo6 : kilometraje,
      // ejemplo7 : ejemplo1,
      // ejemplo8 : ejemplo2,
      // ejemplo9 : ejemplo3,
      // ejemplo10 : ejemplo4,
      marca: 'Chevrolet',
      modelo: 'Camaro',
      color: 'Rojo',
      anio: '2020',
      //Conductor
      nombreCond: 'Duvan',
      apellidoCond: 'Mejia',
      dniCond: '12345678',
      telefonoCond: '12345678',
      emailCond: 'dmejia@ospinternational.com',

    })

    // this.datosVehiculoTeceroForm.controls['ejemplo5'].setValue( placa );
    // this.datosVehiculoTeceroForm.controls['ejemplo6'] = kilometraje;
    // this.datosVehiculoTeceroForm.controls['ejemplo7'] = ejemplo1;
    // this.datosVehiculoTeceroForm.controls['ejemplo8'] = ejemplo2;
    // this.datosVehiculoTeceroForm.controls['ejemplo9'] = ejemplo3;
    // this.datosVehiculoTeceroForm.controls['ejemplo10'] = ejemplo4;
  

    // this.datosVehiculoTeceroForm = this.formBuilder.group({
    //   this.datosVehiculoTeceroForm.ejemplo5: [ 
    //     this.datosVehiculoForm.get('placa').value,
    //   ],
    //   ejemplo6: [ 
    //     this.datosVehiculoForm.get('kilometraje').value,
    //   ],
    //   ejemplo7: [ this.datosVehiculoSegundoForm.get('ejemplo1').value ],
    //   ejemplo8: [ this.datosVehiculoSegundoForm.get('ejemplo2').value ],
    //   ejemplo9: [ this.datosVehiculoSegundoForm.get('ejemplo3').value ],
    //   ejemplo10: [ this.datosVehiculoSegundoForm.get('ejemplo4').value ],

    // });
  }

}
