import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute } from '@angular/router';
import { Base } from 'app/shared/common/common-service.common';
import { ArchivoFacturaUploadDialog } from '../../../archivo/components/archivo-upload/archivoFactura-upload-dialog.component';
import {
    OrdenTrabajo,
} from '../../models/ordentrabajo.model';

@Component({
    selector: 'app-factura-ordentrabajo',
    templateUrl: './factura-ordentrabajo.html',
})
export class FacturaOrdenTrabajoComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private route: ActivatedRoute,
        public dialog: MatDialog,
        private location: Location
    ) {
        super();
    }

    /** Id de la orden de trabajo */
    id!: number;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;
    isAddMode: boolean;
    ordenTrabajo: OrdenTrabajo;


    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];
        //Se inicializa el formulario
        this.createForm();
    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            detalle:[null],
        });
            
    }

    goBack() {
        this.location.back();
        // this.router.navigate(['/ordentrabajo/ordentrabajo']);
    }

    archivoUpload() {
        console.log('The dialog archivoUpload');
        this.isAddMode = false;
        this.dataForm.get('detalle').setValue(null);
        const dialogRef = this.dialog.open(ArchivoFacturaUploadDialog, {
            data: this.id,
            width: '750px',
        });

        dialogRef.afterClosed().subscribe((result) => {
            //console.log('The dialog was closed');
            //console.log('result : '+result);
            //var var2 = result.replace("_","\n");
            this.dataForm.get('detalle').setValue(result);
            this.isAddMode = true;
        });
    }
    
   
}
