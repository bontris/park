import { BreakpointObserver, Breakpoints } from '@angular/cdk/layout';
import { Location } from '@angular/common';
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
    OrdenTrabajo,
} from '../../models/ordentrabajo.model';
import { DomSanitizer } from '@angular/platform-browser';
import { CamaraOtDialogComponent } from '../camara-ot-dialog/camara-ot-dialog.component';
import { MatDialog } from '@angular/material/dialog';

@Component({
    selector: 'app-formulario-ingreso',
    templateUrl: './formulario-ingreso.component.html',
})
export class FormularioIngresoComponent
    extends Base
    implements OnInit, OnDestroy
{
    firma: Firma;
    isUploadSignature: boolean = false;

    /** Formularios */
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

    facingMode: string;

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
        private sanitizer: DomSanitizer,
        private location: Location,
        public dialog: MatDialog
    ) {
        super();
    }

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];
        console.log('id', this.id);
        this.createForm();

        //Consulta los datos de la carga principal del formulario de ingreso
        this.findFormularioIngreso();
        console.log('formulario ingreso', this.camara);
    }

    ngOnDestroy(): void {
        if (this.camara) {
            console.log('ngOnDestroy --> ' + this.camara);
            this.camara.stopStream();
        }
    }

    descargaArchivo(parameter: string, type: string) {
        return (
            this.mediaService
                .descargaArchivo(parameter)
                .subscribe((response: any) => {
                    this.log(`Descargado ${response}`);
                    let blob: any = new Blob([response], {
                        type: 'image/png;',
                    });
                    let url = window.URL.createObjectURL(blob);
                    if (type === 'fotoPlaca') {
                        this.fotoPlaca = url;
                    } else if (type === 'fotoKilometraje') {
                        this.fotoKilometraje = url;
                    }
                }),
            (error: any) => {
                this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
                this.message(`Error descargando archivo. ${error}`, 'error');
            }
        );
    }

    findFormularioIngreso() {
        this.ordenTrabajoService.findFormularioIngreso(this.id).subscribe({
            next: (data: FormularioIngreso) => {
                console.log('data consultada ' + JSON.stringify(data));
                this.vehiculoForm.patchValue({ ...data });
                if (data.fotoPlaca) {
                    console.log('data consultada foto ' + data.fotoPlaca);
                    this.descargaArchivo(data.fotoPlaca, 'fotoPlaca');
                }
                if (data.fotoKilometraje) {
                    this.descargaArchivo(
                        data.fotoKilometraje,
                        'fotoKilometraje'
                    );
                }
                this.tomarFotoPlacaVehiculoForm
                    .get('fotoPlaca')
                    .setValue(data.fotoPlaca);
                this.tomarFotoKilometrajeForm
                    .get('fotoKilometraje')
                    .setValue(data.fotoKilometraje);
                this.firmaForm.get('firma').setValue(data.firma);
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
                console.log('::> getDatosVehiculo' + JSON.stringify(data));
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
            this.datosVehiculoIniciaizacionForm
                .get('firma')
                .setValue(this.firma.dataURL);
        } else {
            this.isUploadSignature = false;
            this.datosVehiculoIniciaizacionForm.get('firma').setValue('');
        }
    }

    createForm(): void {
        this.vehiculoForm = this.formBuilder.group({
            id: [null],
            otId: [null],
            placa: ['', Validators.required],
            // estado: ['', Validators.required],
            // creacion: [null, Validators.required],
            responsable: ['', Validators.required],
            celularResponsable: ['', Validators.required],
            emailResponsable: [''],
            kilometraje: [null, Validators.required],
            claseVehiculo: [null],
            tipoCombustible: [null],
            marca: [''],
            serie: [''],
            notas: [null, Validators.maxLength(250)],
            fecha: [null],
            usuario: [''],
            tieneHerramientas: [false],
        });

        this.tomarFotoPlacaVehiculoForm = this.formBuilder.group({
            fotoPlaca: ['', Validators.required],
        });

        this.tomarFotoKilometrajeForm = this.formBuilder.group({
            fotoKilometraje: ['', Validators.required],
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
            notas: ['',Validators.maxLength(250)],
            tieneHerramientas: [''],
        });
    }

    onSaveStep1() {
        console.log('onSaveStep1');
        let capturesList = this.camara.captures;
        if (capturesList.length === 0) {
            this.message('Por favor, tome la foto de la placa', 'info');
            return;
        }
        // this.savePhotos(`placa_${this.id}_${Date.now()}.jpg`);
        this.camara.ngOnDestroy();
        // this.progresoDeOrdenTrabajo = 10;
    }

    onSaveFormularioIngreso() {
        //   this.savePhoto();
        this.saveFirma();
        //   this.saveFormularioIngreso();
    }

    actualizarOT() {
        let data: ActualizarOrdenTrabajo = {
            otId: this.vehiculoForm.get('otId').value,
            nuevoEstado: 'DIAGNOSTICO',
            notas: this.vehiculoForm.get('notas').value,
        };
        console.log('saveData OrdenTrabajo **************', data);
        this.ordenTrabajoService.actualizarOT(data).subscribe({
            next: (data: OrdenTrabajo) => {
                //this.router.navigate(['/ordentrabajo/ordentrabajo']);
                this.location.back();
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
        this.mapperDataFormularioIngreso();
        this.ordenTrabajoService
            .saveFormularioIngreso(this.formularioIngreso.value)
            .subscribe({
                next: (data) => {
                    console.log(
                        'saveFormulario data guardada ' + JSON.stringify(data)
                    );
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
        this.mapperDataFormularioIngreso();
        this.ordenTrabajoService
            .saveFormularioIngreso(this.formularioIngreso.value)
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
            this.formularioIngreso.get('tipoCombustible').setValue(this.vehiculoForm.get('tipoCombustible').value);
        this.formularioIngreso.get('claseVehiculo').setValue(this.vehiculoForm.get('claseVehiculo').value);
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

    onSavePhotos(type: string) {
        console.log('onSavePhotos');
        this.savePhoto(type);
        this.saveFormulario();
    }

    onSavePhotosIngreso(camera: Camara, type: string) {
        console.log('onSavePhotosIngreso');
        let name = `${this.id}_${
            this.vehiculoForm.get('placa').value
        }_${Date.now()}.jpg`;
        let dataParameter = {
            nombre: name,
            descripcion: this.vehiculoForm.get('otId').value+"_"+this.vehiculoForm.get('placa').value+"_"+Date.now(),
            usuario: JSON.parse(localStorage.getItem('authenticatedData'))
                .username,
        };

        this.mediaService.crearArchivo(dataParameter).subscribe({
            next: (data) => {
                console.log('data crearArchivo ', data);
                // this.fotoId = data.id;
                if (type === 'fotoPlaca') {
                    this.tomarFotoPlacaVehiculoForm
                        .get('fotoPlaca')
                        .setValue(data.id);
                } else if (type === 'fotoKilometraje') {
                    this.tomarFotoKilometrajeForm
                        .get('fotoKilometraje')
                        .setValue(data.id);
                }

                this.saveFormulario();
                const formData = new FormData();
                formData.append('uploadingFiles', camera.blob, name);
                formData.append('option', 'id');
                formData.append('id', data.id);
                formData.append(
                    'userId',
                    JSON.parse(localStorage.getItem('authenticatedData')).userId
                );
                formData.append(
                    'tenantId',
                    JSON.parse(localStorage.getItem('authenticatedData'))
                        .tenantId
                );
                formData.append('source', 'Angular');
                formData.append('apiTraceId', '12345');
                // this.message('Archivo cargado con éxito');
                if (data) {
                    this.mediaService.cargaArchivo(formData).subscribe({
                        next: (data) => {
                            this.log(
                                `Archivo cargado con éxito ${JSON.stringify(
                                    data
                                )}`
                            );
                            // this.message('Archivo cargado con éxito');
                        },
                        error: (err) => {
                            this.message(`${err.errorDescription}`, 'error');
                        },
                    });
                }
            },
            error: (err) => {
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    savePhoto(type: string) {
        console.log('savePhoto ' + this.camara.captures);
        let capturesList = this.camara.captures;
        if (capturesList.length === 0) {
            this.message('Por favor, tome la foto de la placa', 'info');
            return;
        }
        this.savePhotos(`vehiculo_placa_${this.id}_${Date.now()}`, type);
        console.log('savePhoto placa next');
        if (type === 'fotoPlaca') {
            if (this.tomarFotoPlacaVehiculoForm.valid) {
                this.stepper.next();
            }
        } else if (type === 'fotoKilometraje') {
            if (this.tomarFotoKilometrajeForm.valid) {
                this.stepper.next();
            }
        }

        this.camara.ngOnDestroy();
    }

    /** Metodo encargado para llenar internamente  */
    onSendPhoto(capturesList: Camara) {
        console.log('onSendPhoto -> ' + JSON.stringify(capturesList.dataURL));
        if (capturesList === null || capturesList === undefined) {
            this.vehiculoForm.get('placa').setValue(null);
        } else {
            this.vehiculoForm.get('placa').setValue(capturesList.dataURL);
        }
    }

    async savePhotos(nameData: string, type: string) {
        console.log('savePhotos');
        let capturesList = this.camara.captures;
        console.log('capturesList', capturesList);

        for (let i = 0; i < capturesList.length; i++) {
            let name = `${nameData}_${i}.jpg`;
            let dataParameter = {
                nombre: name,
                descripcion: this.vehiculoForm.get('otId').value+"_"+this.vehiculoForm.get('placa').value+"_"+Date.now(),
                usuario: JSON.parse(localStorage.getItem('authenticatedData'))
                    .username,
            };

            this.mediaService.crearArchivo(dataParameter).subscribe({
                next: (data) => {
                    console.log('data crearArchivo ', data);
                    // this.fotoId = data.id;
                    if (type === 'fotoPlaca') {
                        this.tomarFotoPlacaVehiculoForm
                            .get('fotoPlaca')
                            .setValue(data.id);
                    } else if (type === 'fotoKilometraje') {
                        this.tomarFotoKilometrajeForm
                            .get('fotoKilometraje')
                            .setValue(data.id);
                    }

                    this.saveFormulario();
                    const formData = new FormData();
                    formData.append(
                        'uploadingFiles',
                        capturesList[i].blob,
                        name
                    );
                    formData.append('option', 'id');
                    formData.append('id', data.id);
                    formData.append(
                        'userId',
                        JSON.parse(localStorage.getItem('authenticatedData'))
                            .userId
                    );
                    formData.append(
                        'tenantId',
                        JSON.parse(localStorage.getItem('authenticatedData'))
                            .tenantId
                    );
                    formData.append('source', 'Angular');
                    formData.append('apiTraceId', '12345');
                    // this.message('Archivo cargado con éxito');
                    if (data) {
                        this.mediaService.cargaArchivo(formData).subscribe({
                            next: (data) => {
                                this.log(
                                    `Archivo cargado con éxito ${JSON.stringify(
                                        data
                                    )}`
                                );
                                // this.message('Archivo cargado con éxito');
                            },
                            error: (err) => {
                                this.message(
                                    `${err.errorDescription}`,
                                    'error'
                                );
                            },
                        });
                    }
                },
                error: (err) => {
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        }
    }

    saveFirma() {
        console.log('onSaveFirma');
        this.signaturePad.savePNG();
        let userId = JSON.parse(
            localStorage.getItem('authenticatedData')
        ).userId;
        let dataParameter = {
            nombre: `firma_${this.id}_${userId}_${Date.now()}.jpg`,
            descripcion: this.vehiculoForm.get('otId').value+"_"+this.vehiculoForm.get('placa').value,
            usuario: JSON.parse(localStorage.getItem('authenticatedData'))
                .userName,
        };

        this.mediaService.crearArchivo(dataParameter).subscribe({
            next: (data) => {
                console.log('data crearArchivo Firma ', data);
                this.firmaForm.get('firma').setValue(data.id);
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

    dialogcamaraPlaca() {
        console.log('dialogcamaraPlaca que llega ..: ');
        const dialogRef = this.dialog.open(CamaraOtDialogComponent, {
            width: '90%',
            minWidth: '90vw',
            maxHeight: '95vh',
        });
        dialogRef.afterClosed().subscribe((result) => {
            if (result) {
                console.log('result: ', result);
                let url = window.URL.createObjectURL(result.blob);
                this.fotoPlaca = url;
                this.tomarFotoPlacaVehiculoForm
                    .get('fotoPlaca')
                    .setValue(result.dataURL);
                this.onSavePhotosIngreso(result, 'fotoPlaca');
            }
        });
    }

    dialogcamaraKilometraje() {
        console.log('dialogcamaraKilometraje llega ....: ');
        const dialogRef = this.dialog.open(CamaraOtDialogComponent, {
            width: '90%',
            minWidth: '90vw',
            maxHeight: '95vh',
        });
        dialogRef.afterClosed().subscribe((result) => {
            if (result) {
                console.log('result: ', result);
                let url = window.URL.createObjectURL(result.blob);
                this.fotoKilometraje = url;
                this.tomarFotoKilometrajeForm
                    .get('fotoKilometraje')
                    .setValue(result.dataURL);
                this.onSavePhotosIngreso(result, 'fotoKilometraje');
            }
        });
    }
}
