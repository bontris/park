import { Component, OnInit } from "@angular/core";
import { MatDialogRef } from "@angular/material/dialog";
import { UserService } from "app/core/user/user.service";
import { Base, LoggingLevel } from "app/shared/common/common-service.common";
import { Observable } from 'rxjs';

import { MediaService } from "app/shared/media/media.service";
import { split } from "lodash";
import { OrdenTrabajoService } from "app/modules/features/ordentrabajo/services/ordentrabajo.service";
import { FormBuilder, FormGroup } from "@angular/forms";
@Component({
    selector: 'app-archivo-form',
    templateUrl: './archivoFactura-upload-dialog.component.html',
   // styleUrls: ['./archivo-upload-dialog.component.scss']
  })
  export class ArchivoFacturaUploadDialog extends Base implements OnInit {
        constructor(
          public dialogRef: MatDialogRef<ArchivoFacturaUploadDialog>,
          public userService: UserService,
          private ordenTrabajoService: OrdenTrabajoService,
          private mediaService: MediaService,
          private formBuilder: FormBuilder,
        ) {
          super();
        }
    /**   BLOQUE  */

    public currentFile?: File;
    public progress = 0;
    public mensaje = '';
    public fileName = 'Seleccione un Archivo';
    public fileInfos?: Observable<any>;

    dataForm!: FormGroup;
    detalle2: String;
  
    ngOnInit(): void {
     
	    //Se inicializa el formulario
	    this.createForm();   

  }

  createForm() {
    this.dataForm = this.formBuilder.group({
          detalle: [null],
    });
    //this.setData();
  }

  
    onCerrar(): void {
      this.dialogRef.close();
    }


    selectFileFactura(event: any): void {
      console.log('selectFileFactura' + event);
      if (event.target.files && event.target.files[0]) {
        const file: File = event.target.files[0];
        this.currentFile = file;
        this.fileName = this.currentFile.name;
      } else {
        this.fileName = 'Seleccione un Archivo';
      }
    }

    subirFactura(): void {
      this.progress = 0;
      this.mensaje = "";
      var mimeType = this.currentFile.type;
      //console.log('mimeType : '+mimeType);
      if (this.currentFile && mimeType.match(/text\/*/) !== null) {
        let name = this.currentFile.name
        let extension= split(this.currentFile.name,'.');
        console.log("NOMBRE A PONER EN EL ARCHIVO:: "+name+" EXTENSION DEL ARchivo::: "+extension[1] );
        
        let dataParameter = {
          nombre: name + "_" + JSON.parse(localStorage.getItem('authenticatedData')).userId + "_"
            + JSON.parse(localStorage.getItem('authenticatedData')).roleId,
          descripcion: "Archivo subido por Facturas Masivas",
          publico:true,
          usuario: JSON.parse(localStorage.getItem('authenticatedData')).userName,
        };

        this.mediaService.crearArchivo(dataParameter).subscribe({
          next: (data) => {
            //console.log('data crearArchivo ', data);

            let formData = new FormData();
              formData.append('uploadingFiles', this.currentFile);
              formData.append('option', 'id');
              formData.append('id', data.id);
              formData.append('code', data.code);
              formData.append('userId', JSON.parse(localStorage.getItem('authenticatedData')).userId);
              formData.append('source', 'Angular');
              formData.append('tenantId', JSON.parse(localStorage.getItem('authenticatedData')).tenantId);
              formData.append('apiTraceId', 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce');
              this.mediaService.cargaArchivo(formData).subscribe({
                next: (data2) => {
                  this.progress = 100;
                  //this.message('Archivo cargado con éxito');
                  this.ordenTrabajoService.subirFactura(data.code).subscribe({
                      next: (data3: string) => {
                      this.message('El archivo se subió con exito');
                      this.detalle2 = data3;
                      //console.log('detalle : '+this.detalle2);
                      this.dialogRef.close(this.detalle2);
                    },
                    error: (err) => {
                      this.log(`Error ${JSON.stringify(err)}`,LoggingLevel.error);
                      this.message(`${err.errorDescription}`, 'error');
                    },
                  });
                }
                  
              });

          },
          error: (err) => {
            this.message(`${err.errorDescription}`, 'error');
          },
        });
      }else{
        console.log("archivo no valido no se carga");
        this.message('Archivo no Valido', 'error');
      }
    }


  }
     