import { Component, Inject, OnInit, ViewChild } from "@angular/core";
import { MatDialogRef, MAT_DIALOG_DATA } from "@angular/material/dialog";
import { MatPaginator } from "@angular/material/paginator";
import { MatSort } from "@angular/material/sort";
import { MatTableDataSource } from "@angular/material/table";
import { UserService } from "app/core/user/user.service";
import { Archivo } from "app/modules/features/archivo/models/archivo.model";
import { ArchivoService } from "app/modules/features/archivo/services/archivo.service";
import { Base, LoggingLevel } from "app/shared/common/common-service.common";
import { FilterController } from "app/shared/lazydatamodel/models/filter.model";
import { HttpEventType, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { MatSelectChange } from '@angular/material/select';
import { MediaService } from "app/shared/media/media.service";
@Component({
    selector: 'app-archivo-form',
    templateUrl: './archivo-upload-dialog.component.html',
   // styleUrls: ['./archivo-upload-dialog.component.scss']
  })
  export class ArchivoUploadDialog extends Base {
        constructor(
      public dialogRef: MatDialogRef<ArchivoUploadDialog>,
      @Inject(MAT_DIALOG_DATA) public data: any,

      private archivoService: ArchivoService,
      public userService: UserService,
      private mediaService: MediaService
      
    ) {
      super();
    }
   /**   BLOQUE  */

   public currentFile?: File;
   public progress = 0;
   public mensaje = '';
   public fileName = 'Seleccione un Archivo';
   public fileInfos?: Observable<any>;
   /*bloque para previsualizar imagen*/
   public imgURL: any;
   public imagePath: any;
   public mensajePreview: string;
 
   selectFile(event: any): void {
     console.log(' data consultada ' + this.data);
    if (event.target.files && event.target.files[0]) {
      const file: File = event.target.files[0];
      this.currentFile = file;
      this.fileName = this.currentFile.name;
      /*bloque para previsualizar imagen*/
      var mimeType = this.currentFile.type;
      if (mimeType.match(/image\/*/) == null) {
        this.mensajePreview = "Solo se previsualizan imagenes";
        this.imgURL = ''; 
        return;}
    var reader = new FileReader();
    this.imagePath =  this.currentFile;
    reader.readAsDataURL( this.currentFile); 
    reader.onload = (_event) => { 
      this.imgURL = reader.result; 
      this.mensajePreview=null;
      }
      /*fin blooque previusalizar imagen*/
    } else {
      this.fileName = 'Seleccione un Archivo';
    }
  }

  upload(): void {
    this.progress = 0;
    this.mensaje = "";
    
    console.log( typeof( this.currentFile) );
    console.log(this.currentFile);

    if (this.currentFile) {
      let formData = new FormData();
      formData.append('uploadingFiles', this.currentFile);
      formData.append('option', 'id');
      formData.append('id', this.data);
      formData.append('userId', JSON.parse(localStorage.getItem('authenticatedData')).userId);
      formData.append('source', 'Angular');
      formData.append('tenantId', JSON.parse(localStorage.getItem('authenticatedData')).tenantId);
      formData.append('apiTraceId', 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce');
      this.mediaService.cargaArchivo(formData).subscribe({
        next: (data) => {
            this.progress = 100;
            this.message('Archivo cargado con éxito');
        },
        error: (err) => {
            this.message(`${err.errorDescription}`, 'error');
        },
    });

      // this.archivoService.upload(this.currentFile).subscribe(
      //   (event: any) => {
      //     if (event.type === HttpEventType.UploadProgress) {
      //       this.progress = Math.round(100 * event.loaded / event.total);
      //     } 
      
         
      //   },
      //   (err: any) => {
      //     console.log(err);
      //     this.progress = 0;
      //     if (err.error && err.error.message) {
      //       this.mensaje = err.error.message;
      //     } else {
      //       this.mensaje = 'Could not upload the file!';
      //     }
      //     this.currentFile = undefined;
      //   });
    }
  }
 
  onCerrar(): void {
    this.dialogRef.close();
  }
}
     
  