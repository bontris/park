import { BreakpointObserver, Breakpoints } from '@angular/cdk/layout';
import {
    Component,
    OnChanges,
    OnDestroy,
    OnInit,
    SimpleChanges,
    ViewChild,
} from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { MediaService } from 'app/shared/media/media.service';
import { Firma } from 'app/shared/signature/models/signature.model';
import { BehaviorSubject } from 'rxjs';
import { SignatureComponent } from 'app/shared/signature/signature.component';
import { first } from 'rxjs/operators';
import { WebcamSnapshotComponent } from 'app/shared/webcam-snapshot/webcam-snapshot.component';
import { Camara } from 'app/shared/models/camara.model';
import { MatStepper } from '@angular/material/stepper';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { Vehiculo } from 'app/modules/features/vehiculo/models/vehiculo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import {
    ActualizarOrdenTrabajo,
    EstadoOt,
    FormularioIngreso,
    FormularioSalida,
    OrdenTrabajo,
} from '../../models/ordentrabajo.model';
import { DomSanitizer } from '@angular/platform-browser';

@Component({
    selector: 'app-formulario-salida',
    templateUrl: './formulario-salida.component.html',
})
export class FormularioSalidaComponent extends Base implements OnInit {
    firma: Firma;
    isUploadSignature: boolean = false;

    /** Formularios */
    otSalidaForm: FormGroup;
    vehiculoForm: FormGroup;
    tomarFotoPlacaVehiculoForm: FormGroup;
    tomarFotoKilometrajeForm: FormGroup;
    firmaForm: FormGroup;
    formularioIngreso: FormGroup;
    tomarFotoVehiculoForm: FormGroup;
    datosVehiculoIniciaizacionForm: FormGroup;
    datosVehiculoForm: FormGroup;

    fotoPlaca: string;
    fotoKilometraje: string;

    id!: number;

    fotoId: number;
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
        private vehiculoService: VehiculoService,
        private ordenTrabajoService: OrdenTrabajoService,
        private router: Router,
    ) {
        super();
    }

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];
        this.createForm();

        //Consulta los datos de la carga principal del formulario de salida
        this.findFormularioSalida();
    }


    descargaArchivo(parameter: string, type: string) {
        return this.mediaService
            .descargaArchivo(parameter)
            .subscribe((response: any) => {
                this.log(`Descargado ${response}`);
                let blob: any = new Blob([response], { type: 'image/png;' });
                let url = window.URL.createObjectURL(blob);
                if (type === 'fotoPlaca') {
                    this.fotoPlaca =  url;
                } 
            }),
            (error: any) => {
                this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
                this.message(`Error descargando archivo. ${error}`, 'error');
            };
    }

    findFormularioSalida() {
        this.ordenTrabajoService.findFormularioSalida(this.id).subscribe({
            next: (data: FormularioSalida) => {
                console.log('data consultada ' + JSON.stringify(data));
                this.otSalidaForm.patchValue({ ...data });
                //Muestra la imagen de la placa del vehiculo en el detalle 
                this.descargaArchivo(data?.formularioIngreso?.fotoPlaca, 'fotoPlaca');
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    getDatosVehiculo() {
        this.vehiculoService.findVehiculo(this.id).subscribe({
            next: (data: Vehiculo) => {
                console.log('data consultada ' + JSON.stringify(data));
                this.vehiculoForm.get('placa').setValue(data.placa);
                this.vehiculoForm.get('marca').setValue(data.marca);
                this.vehiculoForm.get('modelo').setValue(data.modelo);
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    onSaveSignature(event: Firma): void {
        console.log('onSaveSignature', event);
        this.firma = event;
        if (this.firma && this.firma.dataURL) {
            this.isUploadSignature = true;
            this.firmaForm
                .get('firma')
                .setValue(this.firma.dataURL);
        } else {
            this.isUploadSignature = false;
            this.firmaForm.get('firma').setValue('');
        }
    }

    createForm(): void {
        this.otSalidaForm = this.formBuilder.group({
            id: [null],
            otId: [null],
            fecha: [null],
            usuario: [''],
            formularioIngreso: [null],
            notas: [null],
            firma: [null],
            recibeASatisfaccion: [null],
        });

        this.firmaForm = this.formBuilder.group({
            firma: ['', Validators.required],
        });

        this.formularioIngreso = this.formBuilder.group({
            id: [null],
            otId: ['', Validators.required],
            fecha: [null, Validators.required],
            usuario: ['', Validators.required],
            placa: [null],
            marca: [null],
            serie: ['', Validators.required],
            claseVehiculo: [null],
            tipoCombustible: [null],
            responsable: [null],
            celularResponsable: [null],
            emailResponsable: [null],
            kilometraje: ['', Validators.required],
            fotoPlaca: [null],
            fotoKilometraje: [null],
            firma: [''],
            notas: [''],
            tieneHerramientas: [''],
        });
    }

 

    onSaveFormularioSalidaFirma() {
        this.saveFirma();
    }

    actualizarOT() {
        let data: ActualizarOrdenTrabajo = {
            otId: this.otSalidaForm.get('formularioIngreso').value.otId,
            nuevoEstado: 'CERRADA',
            notas: this.otSalidaForm.get('notas').value,
        };
        console.log('saveData OrdenTrabajo **************', data);
        this.ordenTrabajoService.actualizarOT(data).subscribe({
            next: (data: OrdenTrabajo) => {
                this.router.navigate(['/dashboard/ordentrabajohistorico/show/'+this.otSalidaForm.get('formularioIngreso').value.otId]);
                this.message('Orden de trabajo actualizada con éxito');
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    saveFormulario() {
        console.log('saveFormulario');
        this.ordenTrabajoService
            .saveFormularioSalida(this.otSalidaForm.value)
            .subscribe({
                next: (data) => {
                    console.log('data guardada ' + JSON.stringify(data));
                    // this.message('Datos guardados correctamente');
                    this.stepper.next();
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }

    saveFormularioIngreso() {
        console.log('saveFormularioIngreso ');
        // this.mapperDataFormularioIngreso();
        this.ordenTrabajoService
            .saveFormularioSalida(this.formularioIngreso.value)
            .subscribe({
                next: (data) => {
                    console.log('data guardada ' + JSON.stringify(data));
                    // this.message('Datos guardados correctamente');
                    this.stepper.next();
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }

    mapperDataFormularioIngreso() {
        this.formularioIngreso.get('id').setValue(this.id);
        this.formularioIngreso
            .get('otId')
            .setValue(this.vehiculoForm.get('otId').value);
        this.formularioIngreso
            .get('fecha')
            .setValue(this.vehiculoForm.get('fecha').value);
        // this.formularioIngreso.get('usuario').setValue(this.userService.getUser().nombre);
        this.formularioIngreso
            .get('serie')
            .setValue(this.vehiculoForm.get('serie').value);
        this.formularioIngreso
            .get('usuario')
            .setValue(this.vehiculoForm.get('usuario').value);
        this.formularioIngreso
            .get('marca')
            .setValue(this.vehiculoForm.get('marca').value);
        this.formularioIngreso
            .get('placa')
            .setValue(this.vehiculoForm.get('placa').value);
        this.formularioIngreso
            .get('kilometraje')
            .setValue(this.vehiculoForm.get('kilometraje').value);
        this.formularioIngreso
            .get('fotoPlaca')
            .setValue(this.tomarFotoPlacaVehiculoForm.get('fotoPlaca').value);
        this.formularioIngreso
            .get('fotoKilometraje')
            .setValue(
                this.tomarFotoKilometrajeForm.get('fotoKilometraje').value
            );
        console.log('this.firma ---> ' + this.firmaForm.get('firma').value);
        this.formularioIngreso
            .get('firma')
            .setValue(this.firmaForm.get('firma').value);
        this.formularioIngreso
            .get('tieneHerramientas')
            .setValue(this.vehiculoForm.get('tieneHerramientas').value);
        // if(this.vehiculoForm.get('tipoCombustible').value){
        //     this.formularioIngreso.get('tipoCombustible').setValue(this.vehiculoForm.get('tipoCombustible').value);
        // }
        // this.formularioIngreso.get('claseVehiculo').setValue(this.vehiculoForm.get('claseVehiculo').value);
        this.formularioIngreso
            .get('responsable')
            .setValue(this.vehiculoForm.get('responsable').value);
        this.formularioIngreso
            .get('celularResponsable')
            .setValue(this.vehiculoForm.get('celularResponsable').value);
        this.formularioIngreso
            .get('emailResponsable')
            .setValue(this.vehiculoForm.get('emailResponsable').value);
        this.formularioIngreso
            .get('notas')
            .setValue(this.vehiculoForm.get('notas').value);
    }


  
   

    saveFirma() {
        console.log('onSaveFirma');
        this.signaturePad.savePNG();
        let userId = JSON.parse(
            localStorage.getItem('authenticatedData')
        ).userId;
        let dataParameter = {
            nombre: `firma_${this.id}_${userId}_${Date.now()}.jpg`,
            descripcion: this.otSalidaForm.get('notas').value,
            usuario: JSON.parse(localStorage.getItem('authenticatedData'))
                .userName,
        };

        this.mediaService.crearArchivo(dataParameter).subscribe({
            next: (data) => {
                console.log('data crearArchivo Firma ', data);
                this.firmaForm.get('firma').setValue(data.id);
                this.otSalidaForm.value.firma=data.id;
                this.saveFormulario();
                const formData = new FormData();
                formData.append('uploadingFiles', this.firma.blob);
                formData.append('option', 'id');
                formData.append('id', data.id);
                formData.append(
                    'userId',
                    JSON.parse(localStorage.getItem('authenticatedData')).userId
                );
                formData.append('source', 'Angular');
                formData.append(
                    'tenantId',
                    JSON.parse(localStorage.getItem('authenticatedData'))
                        .tenantId
                );
                formData.append('apiTraceId', '12345');
                this.mediaService.cargaArchivo(formData).subscribe({
                    next: (data) => {
                        this.log(
                            `Archivo cargado con éxito ${JSON.stringify(data)}`
                        );
                        // this.message('Archivo cargado con éxito');
                        this.actualizarOT();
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

    onInspeccion() {
        let placa = this.datosVehiculoForm.get('placa').value;
        let kilometraje = this.datosVehiculoForm.get('kilometraje').value;
    }
}
