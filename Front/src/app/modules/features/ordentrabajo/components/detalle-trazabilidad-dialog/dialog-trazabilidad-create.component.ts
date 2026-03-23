import { Component, Inject, OnInit, Optional, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DomSanitizer } from '@angular/platform-browser';
import { ActivatedRoute } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Trazabilidad2Ot } from 'app/modules/features/trazabilidadot/models/trazabilidadot.model';
import { TrazabilidadOtService } from 'app/modules/features/trazabilidadot/services/trazabilidadot.service';
import { Base } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

@Component({
    selector: 'app-dialogtrazabilidaddialog-form',
    templateUrl: 'dialog-trazabilidad-create.component.html',
})
export class DialogTrazabilidadDialog extends Base implements OnInit {
    constructor(
        public dialogRef: MatDialogRef<DialogTrazabilidadDialog>,
        @Optional() @Inject(MAT_DIALOG_DATA) public dataTrazabilidad: Trazabilidad2Ot,
        public userService: UserService,
        private formBuilder: FormBuilder,
        private trazabilidadOtService: TrazabilidadOtService,
        private route: ActivatedRoute,
        private sanitizer: DomSanitizer,
    ) {
        super();
    }

    id!: number;
    dataForm!: FormGroup;
    trazabilidad: Trazabilidad2Ot;
    id2: any;


    ngOnInit(): void {
	    this.createForm();   
    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
      otId: [null],
      fecha: [null],
      fechaFin: [null],
	    fechaLimite: [null],
      usuario: [null],
      descripcion: [null],
	    notas: [null],
    }, );
    this.setData();
  }
  setData()  {
    console.log("valores para el form "+ JSON.stringify(this.dataTrazabilidad));

    this.dataForm.patchValue({ 
      ...this.dataTrazabilidad,
    });
    this.id = this.dataTrazabilidad.id;
   }

 
  /** Consulta la data del componente */
  findTrazabilidadOt() {
    if (this.id) {
      this.trazabilidadOtService.findTrazabilidadOt(this.id).subscribe({
        next: (data: Trazabilidad2Ot) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          this.trazabilidad = data;
          console.log('trazabilidad : '+JSON.stringify(this.trazabilidad));
        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }
    /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: "error",
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

    onCerrar(): void {
        this.dialogRef.close();
    }

}
function MD_DIALOG_DATA(MD_DIALOG_DATA: any) {
  throw new Error('Function not implemented.');
}

