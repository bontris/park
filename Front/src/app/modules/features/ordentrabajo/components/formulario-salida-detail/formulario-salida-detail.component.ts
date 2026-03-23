import {
    Component,
    OnInit,
    SecurityContext,
} from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { LoggingLevel } from 'app/shared/common/common-service.common';
import { MediaService } from 'app/shared/media/media.service';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import {
    FormularioIngreso,
    OrdenTrabajo, FormularioSalida,
} from '../../models/ordentrabajo.model';
import { DomSanitizer } from '@angular/platform-browser';

import * as html2pdf from 'html2pdf.js';
import { Location } from '@angular/common';
import { Archivo } from 'app/modules/features/archivo/models/archivo.model';
import { saveAs } from 'file-saver';

@Component({
  selector: 'app-formulario-salida-detail',
  templateUrl: './formulario-salida-detail.component.html',
  
})
export class FormularioSalidaDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private mediaService: MediaService,
    private userService: UserService,
    private route: ActivatedRoute,
    private router: Router,
    private vehiculoService: VehiculoService,
    private ordenTrabajoService: OrdenTrabajoService,
    private sanitizer:DomSanitizer,
    private location: Location
  ) { }

    id!: number;
  
    isAddMode!: boolean;
    
    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;
    formularioIng!: FormGroup;
    formularioSal!: FormGroup;
    ordenTrabajo: OrdenTrabajo;
    vehiculoForm: FormGroup;
    formularioIngreso: FormularioIngreso;
    formularioSalida: FormularioSalida;
    fotoPlaca: string;
    fotoKilometraje: string;
    firmaSalida:String;
    base64data:string;
    mysrc:string;
    idOrtr:number


  ngOnInit(): void {
    console.log("log ngOnInit::"+this.route.snapshot.params['id']);
    this.id = this.route.snapshot.params['id'];
    // Consulta los datos necesarios para el formulario
    this.initForm();
    this.createForm();
  }

   /** Realiza las consultas iniciales al cargar el componente */
   async initForm() {
    //Busca el registro
     await this.findFormularioSalida();
    
   
   
    
  }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
      placa: [null],
      creacion: [null],
      usuarioCreacion: [null],
      estado: [null],
      descripcion: [null],
      taller: [null],
      entidad: [null],
      formularioIngreso: [null],
      formularioSalida: [null],
      cierre: [null],
      notas: [null],
      totalCotizado: [null],
      totalCerrado: [null],
    }, );
    this.formularioSal = this.formBuilder.group({
      id: [null],
      otId: [''],
      usuario: [''],
      firma:[''], 
      notas: [''],
      recibeasatisfaccion: [''],
  });
  this.formularioIng = this.formBuilder.group({
    id: [null],
    otId: [''],
    fecha: [null],
    usuario: [''],
    placa: [null],
    marca: [null],
    serie: [''],
    claseVehiculo: [null],
    tipoCombustible: [null],
    responsable: [null],
    celularResponsable: [null],
    emailResponsable: [null],
    kilometraje: [''],
    fotoPlaca: [null],
    fotoKilometraje: [null],
    firma: [''],
    notas: [''],
    tieneHerramientas: [''],
});
  }

  goBack() {
    this.location.back();
    // this.router.navigate(['/ordentrabajo/ordentrabajo/show/'+this.idOrtr]);
  }

  printPDF() {
    const options={
      filename: 'Detalle formulario Salida.pdf',
      image:{type:'png'},
      html2canvas:{},
      pagebreak: { mode:'avoid-all'},
      jsPDF:{orientation:'portrait'}
    };

    const content: Element = document.getElementById("pdf");

    html2pdf().from(content).set(options).save();

  }

  sanitize(url:string){
    return this.sanitizer.sanitize(SecurityContext.RESOURCE_URL, this.sanitizer.bypassSecurityTrustResourceUrl(url));
}

findFormularioSalida() {
  this.ordenTrabajoService.findFormularioSalida(this.id).subscribe({
      next: (data: FormularioSalida) => {
          console.log('data consultada FormularioSalida ' + JSON.stringify(data));
          this.formularioSal.patchValue({ ...data });
          this.formularioSalida = data;
          if (data.firma) {
            this.descargaArchivo(data.firma, 'firma');
        }
        this.ordenTrabajoService.findFormularioIngreso(data.formularioIngreso.id).subscribe({
          next: (dataI: FormularioIngreso) => {
            console.log('data consultada FormularioIngreso' + JSON.stringify(dataI));
          this.formularioIng.patchValue({ ...data });
          this.formularioIngreso = dataI;
          if (dataI.fotoPlaca) {
              console.log('data consultada foto ' + dataI.fotoPlaca);
              this.descargaArchivo(dataI.fotoPlaca, 'fotoPlaca');
          }
          if (dataI.fotoKilometraje) {
              this.descargaArchivo(dataI.fotoKilometraje, 'fotoKilometraje');
          }

        this.findOrdenTrabajo(this.formularioIngreso.otId);

      },
      error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    },
    });
      },
      error: (err) => {
          this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
          this.message(`${err.errorDescription}`, 'error');
      },
      
  });
  
}
  /** Consulta la data del componente */
  findOrdenTrabajo(idOT) {
   
    if (idOT) {
      this.ordenTrabajoService.findOrdenTrabajo(idOT).subscribe({
          next: (data: OrdenTrabajo) => {
              this.dataForm.patchValue({
                  ...data,
              });
              this.ordenTrabajo = data;
              console.log('findOrdenTrabajo ', JSON.stringify(data));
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
  log(arg0: string, error: string) {
    throw new Error('Method not implemented.');
  }
  message(arg0: string, arg1: string) {
    throw new Error('Method not implemented.');
  }


descargaArchivo(parameter: string, type: string) {
  return this.mediaService
      .descargaArchivo(parameter)
      .subscribe((response: any) => {
         // this.log(`Descargado ${response}`, LoggingLevel.info);
          let blob: any = new Blob([response], { type: 'image/png;' });
          let url = window.URL.createObjectURL(blob);
          if (type === 'fotoPlaca') {
              this.fotoPlaca = this.sanitize(url);
              console.log("URL IMAGEn::::"+this.fotoPlaca);   
          } else if( type === 'fotoKilometraje' ) {
              this.fotoKilometraje = this.sanitize(url);
              console.log("URL IMAGEn::::"+this.fotoKilometraje);   
          }else {
            this.firmaSalida = this.sanitize(url);
            console.log("URL IMAGEn::::"+this.firmaSalida);   
          }
      }),
      (error: any) => {
          this.log(`Error ${JSON.stringify(error)}`, LoggingLevel.error);
          this.message(`Error descargando archivo. ${error}`, 'error');
      };
}

download(archivo: string) {
  
  return this.mediaService
  .FindArchivo(archivo)
  .subscribe((data: Archivo) => {
    this.mediaService.descargaArchivo(data.id).subscribe((response: any)=> {
      let blob:any = new Blob([response], { type: 'text/json; charset=utf-8' });
      let url = window.URL.createObjectURL(blob);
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
