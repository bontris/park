import { Component, ElementRef, Inject, OnInit, Optional, ViewChild } from '@angular/core';
import { MatDialog, MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { UserService } from 'app/core/user/user.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FormBuilder, FormGroup } from '@angular/forms';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { Router } from '@angular/router';
import { RepuestosOtService } from 'app/modules/features/repuestosot/services/repuestosot.service';
import { ShowDtoRepuestosOt } from 'app/modules/features/repuestosot/models/repuestosot.model';
import { RepuestosOt } from '../../models/repuestosot.model';
import { Observable } from 'rxjs/internal/Observable';
import { MediaService } from 'app/shared/media/media.service';
import { split } from 'lodash';
import { CamaraOtDialogComponent } from '../camara-ot-dialog/camara-ot-dialog.component';
import { Camara } from 'app/shared/models/camara.model';


@Component({
  selector: 'app-editar-repuesto-ot-dialog',
  templateUrl: './editar-repuesto-ot-dialog.component.html',

})
export class EditarRepuestoOTDialogComponent extends Base implements OnInit {

  constructor(
    public dialogRef: MatDialogRef<EditarRepuestoOTDialogComponent>,
    @Optional() @Inject(MAT_DIALOG_DATA) public dataRep: RepuestosOt,
    public userService: UserService,
    private repuestootService: RepuestosOtService,
    private formBuilder: FormBuilder,
    private mediaService: MediaService,
    private ordentrabajoService: OrdenTrabajoService,
    private router: Router,
    public dialog: MatDialog,
    ) { 
      super();
    }

  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /**   BLOQUE  */

  public currentFile?: File=null;
  public progress = 0;
  public mensaje = '';
  public fileName = 'Seleccione un Archivo';
  public fileInfos?: Observable<any>;
  /*bloque para previsualizar imagen*/
  public imgURL: any;
  public imagePath: any;
  public mensajePreview: string;

  @ViewChild('myInputFile') myInputVariable: ElementRef;

  ngOnInit(): void {
     
	    // Consulta los datos necesarios para el formulario
	    //this.initForm();
	
	    //Se inicializa el formulario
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
   
  
   setData()  {
    console.log("valores para el form "+ JSON.stringify(this.dataRep));

    this.dataForm.patchValue({ 
      ...this.dataRep,
    });

   }
  
  saveData() {
    
    console.log('saveData RepuestosOt **************' + JSON.stringify(this.dataForm.value));
    if(this.currentFile !=null)
    var mimeType = this.currentFile.type;
    console.log("type:: "+mimeType);
    if (this.currentFile && (mimeType.match(/image\/*/) !== null || mimeType.match(/pdf\/*/) !== null)) {
    this.progress = 0;
    this.mensaje = "";
    //console.log( typeof( this.currentFile) );
    console.log(this.currentFile);
     let name = this.currentFile.name
     let extension= split(this.currentFile.name,'.');
   console.log("NOMBRE A PONER EN EL ARCHIVO:: "+name+" EXTENSION DEL ARchivo::: "+extension[1] );
   
   
   /**bloque crear archivo */
   
               let dataParameter = {
                   nombre: name,
                   descripcion: "Archivo subido por modulo de repuestos OT-Evidencia",
                   publico:true,
                   usuario: JSON.parse(localStorage.getItem('authenticatedData'))
                       .userName,
               };
   
               this.mediaService.crearArchivo(dataParameter).subscribe({
                   next: (data) => {
                       console.log('data crearArchivo ', data);
                       // this.fotoId = data.id;
                   
   
      let formData = new FormData();
      formData.append('uploadingFiles', this.currentFile);
      formData.append('option', 'id');
      formData.append('id', data.id);
      formData.append('userId', JSON.parse(localStorage.getItem('authenticatedData')).userId);
      formData.append('source', 'Angular');
      formData.append('tenantId', JSON.parse(localStorage.getItem('authenticatedData')).tenantId);
      formData.append('apiTraceId', 'f9ad513d-2a62-4ea7-b04b-73ac8d88afce');
      this.mediaService.cargaArchivo(formData).subscribe({
        next: (data2) => {
            this.progress = 100;
           // this.message('Archivo cargado con éxito');
         let nuevoRepOT=this.dataForm.value;
         nuevoRepOT.evidencia='/id/'+ data.id ;
         console.log("::::::::.nuevoRepOT:::::::"+JSON.stringify(nuevoRepOT));
        this.repuestootService.updateRepuestosOt(this.dataRep.id, nuevoRepOT).subscribe({
                   next: (dataR: RepuestosOt) => {
                       this.message('Registro actualizado con éxito');
                       this.dialogRef.close(true);
                   },
                   error: (err) => {
                       this.log(
                           `Error ${JSON.stringify(err)}`,
                           LoggingLevel.error
                       );
                       this.message(`${err.errorDescription}`, 'error');
                   },
               });
        
        },
        error: (err) => {
            this.message(`${err.errorDescription}`, 'error');
        },
    });
   }, 
   error: (err) => {
     this.message(`${err.errorDescription}`, 'error');
   },
   });
   
   }else{
        console.log("archivo vacio no se carga, solo guarda al info del repuesto");
        this.repuestootService.updateRepuestosOt(this.dataRep.id, this.dataForm.value).subscribe({
          next: (dataR: RepuestosOt) => {
              this.message('Registro actualizado con éxito');
              this.dialogRef.close(true);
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
    
   
onCerrar(): void {
        this.dialogRef.close();
    }


selectFile(event: any): void {
 
 if (event.target.files && event.target.files[0]) {
   const file: File = event.target.files[0];
   this.currentFile = file;
   this.fileName = this.currentFile.name;
   /*bloque para previsualizar imagen*/
   var mimeType = this.currentFile.type;
   if (mimeType.match(/image\/*/) == null) {
     this.mensajePreview = "Solo se previsualizan imagenes, por favor cague un archivo de tipo imagen";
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

dialogcamara(){
  console.log("dialogcamara que llega ..: ");
  const dialogRef = this.dialog.open(CamaraOtDialogComponent,  {  width: '70%', minWidth: '70vw', maxHeight: '75vh' });
      dialogRef.afterClosed().subscribe(result => {
        if(result) {
         
          this.fileName ='Seleccione un Archivo';
          this.currentFile =null;
          this.imgURL =result.dataURL;
          this.mensajePreview=null;
          this.currentFile = new File([result.blob],'Foto Camara repuestosOT.jpg',{ type: "image/jpeg" });
        
          console.log(this.currentFile);
        }
             
          }); 

}



}
