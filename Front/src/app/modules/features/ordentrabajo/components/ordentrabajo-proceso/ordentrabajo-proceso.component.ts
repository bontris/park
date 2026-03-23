import { BreakpointObserver, Breakpoints } from '@angular/cdk/layout';
import { Component, OnChanges, OnInit, SimpleChanges, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Base } from 'app/shared/common/common-service.common';
import { MediaService } from 'app/shared/media/media.service';
import { Firma } from 'app/shared/signature/models/signature.model';
import { BehaviorSubject } from 'rxjs';
import { SignatureComponent } from 'app/shared/signature/signature.component';
import { first } from 'rxjs/operators';
import { WebcamSnapshotComponent } from 'app/shared/webcam-snapshot/webcam-snapshot.component';
import { Camara } from 'app/shared/models/camara.model';
import { MatStepper } from '@angular/material/stepper';

@Component({
  selector: 'app-ordentrabajo-proceso-wizard',
  templateUrl: './ordentrabajo-proceso-wizard.component.html'
})
export class OrdentrabajoProcesoWizardComponent extends Base implements OnInit {

  firma: Firma;
  isUploadSignature: boolean = false;

  /** Formularios */
  tomarFotoPlacaForm: FormGroup;
  tomarFotoVehiculoForm: FormGroup;
  datosVehiculoIniciaizacionForm: FormGroup;
  datosVehiculoForm: FormGroup;

  id!: number;

  @ViewChild(SignatureComponent) signaturePad: SignatureComponent;
  @ViewChild(WebcamSnapshotComponent) camara: WebcamSnapshotComponent;

  @ViewChild('stepper') stepper: MatStepper;

  progresoDeOrdenTrabajo: number;
  /** Placa seleccionado */
  placaSelectValue: any;
  constructor(
    private formBuilder: FormBuilder,
    private mediaService: MediaService,
    private userService: UserService,
    private route: ActivatedRoute,
  ) { 
    super();
  }

  ngOnInit(): void {
    this.id = this.route.snapshot.params['id'];
    this.createForm();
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
    
    this.tomarFotoPlacaForm = this.formBuilder.group({
      placa: ['', Validators.required],
      fotoPlaca: ['', Validators.required],
      descripcion: [''],
    });

    this.tomarFotoVehiculoForm = this.formBuilder.group({
      fotoVehiculo: ['', Validators.required],
      descripcion: [''],
    });

    this.datosVehiculoIniciaizacionForm = this.formBuilder.group({
      firma: [''],
      foto: ['', ],
    });

    //Primer formulario
    this.datosVehiculoForm = this.formBuilder.group({
      // placa: ['', Validators.required],
      kilometraje: ['', Validators.required],
    });

  }

  onSaveStep1() {
    console.log('onSaveStep1');
    let capturesList = this.camara.captures;
    if( capturesList.length === 0 ) {
      this.message('Por favor, tome la foto de la placa', 'info');
      return;
    }
    this.savePhotos(`placa_${this.id}_${Date.now()}.jpg`);
    this.camara.ngOnDestroy();
    // this.progresoDeOrdenTrabajo = 10;
  }

  onSaveStep2() {
    console.log('onSaveStep2 ' + this.camara.captures );
    let capturesList = this.camara.captures;
    if( capturesList.length === 0 ) {
      this.message('Por favor, tome la foto del vehiculo', 'info');
      return;
    }
    this.savePhotos(`vehiculo_${this.id}_${Date.now()}`);
    this.camara.ngOnDestroy();
  }
  
  /** Metodo encargado para llenar internamente  */
  onSendPhoto(capturesList :Camara[]) {
    console.log('selectedIndex ', this.stepper.selectedIndex);
    if(  this.stepper.selectedIndex === 0 ) {
      if( capturesList.length === 0 ) {
        this.tomarFotoPlacaForm.get('fotoPlaca').setValue(null);
      } else {
        this.tomarFotoPlacaForm.get('fotoPlaca').setValue(capturesList[0].dataURL);
        // console.log('onSaveStep1', this.tomarFotoPlacaForm.get('fotoPlaca').value);
      }
    } else if( this.stepper.selectedIndex === 1 ) {
      if( capturesList.length === 0 ) {
        this.tomarFotoVehiculoForm.get('fotoVehiculo').setValue(null);
      } else {
        this.tomarFotoVehiculoForm.get('fotoVehiculo').setValue(capturesList[0].dataURL);
      }
    }

      
    
  }

  savePhotos(nameData: string, description: string = '') {
    console.log('savePhotos');
    let capturesList = this.camara.captures;
    console.log('capturesList', capturesList);

    for(let i = 0; i < capturesList.length; i++) {
      let name = `${nameData}_${i}.jpg`
      let dataParameter = {
        "nombre" : name,
        "descripcion" : description,
        "usuario" : JSON.parse(localStorage.getItem('authenticatedData')).username,
      } 
      let data = this.mediaService.crearArchivo(dataParameter).subscribe({
        next: () => {
          const formData = new FormData();
          formData.append('uploadingFiles',  capturesList[i].blob, name);
          formData.append('option', 'id');
          formData.append('id', String(this.id));  //// 
          formData.append('userId', String(this.id));
          formData.append('source', 'Angular');
          formData.append('tenantId', 'sm');
          formData.append('apiTraceId', '12345');
          this.mediaService.cargaArchivo(formData).subscribe({
            next: (data) => {
                this.message('Archivo cargado con éxito');
            },
            error: (err) => {
                this.message(`${err.errorDescription}`, 'error');
            },
        });
            // this.message('Archivo cargado con éxito');
        },
        error: (err) => {
            this.message(`${err.errorDescription}`, 'error');
        },
    });
  }
  }

  onSaveFirma() {
    console.log('onSaveFirma');


    this.signaturePad.savePNG();
    // this.savePhotos();

    let dataParameter = {
      "nombre" : `firma_${this.id}_${Date.now()}.jpg`,
      "codigo" : null,
      "tipo" : null,
      "publico" : true,
      "descripcion" : "prueba",
      "usuario" : JSON.parse(localStorage.getItem('authenticatedData')).username,
    } 

    this.mediaService.crearArchivo(dataParameter).subscribe({
      next: (data) => {
        let img = new Image;
        img.src = this.firma.dataURL;
        const formData = new FormData();
        // let file = new File([this.firma.blob], "firma.jpg");

        // formData.append('uploadingFiles',  file, 'firma.jpg');
        formData.append('uploadingFiles',  this.firma.blob, 'firma.jpg');
        formData.append('option', 'id');
        formData.append('id', JSON.parse(localStorage.getItem('authenticatedData')).id);  
        formData.append('userId', JSON.parse(localStorage.getItem('authenticatedData')).userId);
        formData.append('source', 'Angular');
        formData.append('tenantId', JSON.parse(localStorage.getItem('authenticatedData')).tenantId);
        formData.append('apiTraceId', '12345');
        this.mediaService.cargaArchivo(formData).subscribe({
          next: (data) => {
              
              this.message('Archivo cargado con éxito');
          },
          error: (err) => {
              this.message(`${err.errorDescription}`, 'error');
          },
      });
          this.message('Archivo cargado con éxito');
      },
      error: (err) => {
          this.message(`${err.errorDescription}`, 'error');
      },
  });

    
  

  }

  onInspeccion() {
    let placa = this.datosVehiculoForm.get('placa').value;
    let kilometraje = this.datosVehiculoForm.get('kilometraje').value;
  
  }

}

