import { Component, Inject, OnInit, Optional, SecurityContext } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { UserService } from 'app/core/user/user.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FormBuilder, FormGroup } from '@angular/forms';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { Router } from '@angular/router';
import { RepuestosOtService } from 'app/modules/features/repuestosot/services/repuestosot.service';
import { RepuestosOt } from '../../models/repuestosot.model';
import { MediaService } from 'app/shared/media/media.service';
import { DomSanitizer } from '@angular/platform-browser';
import { saveAs } from 'file-saver';
import { Archivo } from 'app/modules/features/archivo/models/archivo.model';

@Component({
  selector: 'app-detail-repuesto-ot-dialog',
  templateUrl: './detail-repuesto-ot-dialog.component.html',
 
})
export class DetailRepuestoOTDialogComponent extends Base implements OnInit {

  constructor( 
    public dialogRef: MatDialogRef<DetailRepuestoOTDialogComponent>,
    @Optional() @Inject(MAT_DIALOG_DATA) public dataRep: RepuestosOt,
    public userService: UserService,
    private repuestootService: RepuestosOtService,
    private formBuilder: FormBuilder,
    private mediaService: MediaService,
    private ordentrabajoService: OrdenTrabajoService,
    private router: Router,
    private sanitizer:DomSanitizer,) { 
      super()
    }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  evidenciaImagen: string=null;

  evidenciapdf:boolean



  ngOnInit(): void {
      
	    this.createForm();   
  }
  createForm() {
    this.dataForm = this.formBuilder.group({
            id: [],
            otId: [null],
            fecha: [null],
            codigoRepuesto: [null],
            nombreRepuesto: [null],
            valorSinIva: [null],
            valorIva: [null],
            fechaFinGarantia: [null],
            adicional: [null],
            aprobado: [null],
            usuario: [null],
            notas: [null],
            unidades: [null],
            evidencia: [null],
    });
    this.setData();
  }
  setData()  {
    console.log("valores para el form "+ JSON.stringify(this.dataRep));

    this.dataForm.patchValue({ 
      ...this.dataRep,
    });
    if(this.dataForm.get(['aprobado']).value==true){
    this.dataForm.get(['aprobado']).setValue("SI");
    }else{
      this.dataForm.get(['aprobado']).setValue("NO");
    }
    if(this.dataForm.get(['adicional']).value==true){
      this.dataForm.get(['adicional']).setValue("SI");
    }else{
        this.dataForm.get(['adicional']).setValue("NO");
    }

    if(this.dataRep.evidencia){
      let id= this.dataRep.evidencia.split('/')
      console.log("id para el descarga"+ JSON.stringify(id));
     this.descargaArchivo(id[2]);
    }

   }

onCerrar(): void {
    this.dialogRef.close();
}

sanitize(url:string){
  return this.sanitizer.sanitize(SecurityContext.RESOURCE_URL, this.sanitizer.bypassSecurityTrustResourceUrl(url));
}
descargaArchivo(parameter: string) {

  this.mediaService.FindArchivo(parameter).subscribe((data: Archivo) => {
    // this.log(`Descargado ${response}`, LoggingLevel.info);
    console.log("tipo  descargaArchivo::"+data.tipo);
    if(data.tipo.match(/pdf\/*/)!==null){
      console.log("entra en el if::::"+data.tipo.match(/pdf\/*/)); 
      this.evidenciapdf = true;
    }else{
      console.log("Entra en el Else ::::"+data.tipo.match(/pdf\/*/)); 
      return this.mediaService
      .descargaArchivo(parameter)
      .subscribe((response: any) => {
         // this.log(`Descargado ${response}`, LoggingLevel.info);
         console.log("response  descargaArchivo::"+response.type);
          let blob: any = new Blob([response], { type: 'image/png;' });
          let url = window.URL.createObjectURL(blob);
          this.evidenciapdf = false;
            this.evidenciaImagen = this.sanitize(url);
            console.log("URL IMAGEn::::"+this.evidenciaImagen); 
           
        
      }),
      (error: any) => {
          this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
          this.message(`Error descargando archivo. ${error}`, 'error');
      };

    }
        
  }),
  (error: any) => {
    this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
    this.message(`Error descargando archivo. ${error}`, 'error');
  };
  
}

download(archivo: string) {
  let id= archivo.split('/')
  console.log("id para el descarga"+ JSON.stringify(id));
  return this.mediaService
  .FindArchivo(id[2])
  .subscribe((data: Archivo) => {
    this.mediaService.descargaArchivo(data.id).subscribe((response: any)=> {
      let blob:any = new Blob([response], { type: 'text/json; charset=utf-8' });
      let url = window.URL.createObjectURL(blob);
      let nombre=
      saveAs(blob, data.nombre);
      console.log('Se ha descargado correctamente!! '+url);	}),
         (error: any) => console.log('Error downloading the file'),
      () => console.info('File downloaded successfully');
   
  }),
  (error: any) => {
      this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
      this.message(`Error descargando archivo. ${error}`, 'error');
  };
  
}

}


