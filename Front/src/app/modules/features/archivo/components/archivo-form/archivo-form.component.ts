import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { Archivo, ShowDtoArchivo } from '../../models/archivo.model';
import { ArchivoService } from '../../services/archivo.service';
import { ArchivoUploadDialog } from '../archivo-upload/archivo-upload-dialog.component';
import {
    MatDialog,
    MatDialogRef,
    MAT_DIALOG_DATA,
} from '@angular/material/dialog';
import { MediaService } from 'app/shared/media/media.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-archivo-form',
    templateUrl: './archivo-form.component.html',
})
export class ArchivoFormComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private archivoService: ArchivoService,
        private router: Router,
        private route: ActivatedRoute,
        public dialog: MatDialog,
        private mediaService: MediaService
    ) {
        super();
    }

    id!: number;

    isAddMode!: boolean;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

        this.isAddMode = !this.id;

        // Consulta los datos necesarios para el formulario
        this.initForm();

        //Se inicializa el formulario
        this.createForm();
    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            codigo: [null],
            nombre: [null],
            publico: [null],
            descripcion: [null],
        });
    }

    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {
        //Busca el registro
        this.findArchivo();

        //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
        // Agregar async al metodo:      async initForm() {
        // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
    }

    goBack() {
        this.router.navigate(['/archivo/archivo']);
    }

    onSubmit() {
        if (this.dataForm.invalid) {
            this.message('Formulario invalido');
            return;
        }
        this.saveData();
    }

    /***************************************************************************************************************
     *                                          Consultas
     **************************************************************************************************************/

    /** Consulta la data del componente */
    findArchivo() {
        if (this.id) {
            this.archivoService.findArchivo(this.id).subscribe({
                next: (data: ShowDtoArchivo) => {
                    this.dataForm.patchValue({
                        ...data,
                    });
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
    }

    saveData() {
        if (this.isAddMode) {
            let dataParameter = {
                nombre: this.dataForm.get('nombre').value,
                publico: this.dataForm.get('publico').value,
                descripcion: this.dataForm.get('descripcion').value,
                usuario : JSON.parse(localStorage.getItem('authenticatedData')).userName,
            };
            this.mediaService.crearArchivo(dataParameter).subscribe({
                next: (data) => {
                    this.message('Archivo cargado con éxito');
                    this.router.navigate(['/archivo/archivo']);
                },
                error: (err) => {
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            console.log('Update ' + this.dataForm.value);
            this.archivoService
                .updateArchivo(this.id, this.dataForm.value)
                .subscribe({
                    next: (data: Archivo) => {
                        this.message('Registro actualizado con éxito');
                        this.router.navigate(['/archivo/archivo']);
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
    }

    archivoUpload() {
        console.log('The dialog archivoUpload');
        const dialogRef = this.dialog.open(ArchivoUploadDialog, {
            data: this.id,
            width: '750px',
        });

        dialogRef.afterClosed().subscribe((result) => {
            console.log('The dialog was closed');
        });
    }
}
