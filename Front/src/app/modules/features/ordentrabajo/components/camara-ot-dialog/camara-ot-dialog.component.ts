import { Component, OnInit } from '@angular/core';
import { MatDialog, MatDialogRef } from '@angular/material/dialog';
import { UserService } from 'app/core/user/user.service';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { MediaService } from 'app/shared/media/media.service';
import { DomSanitizer } from '@angular/platform-browser';
import { WebcamSnapshotComponent } from 'app/shared/webcam-snapshot/webcam-snapshot.component';
import { Camara } from 'app/shared/models/camara.model';
import { Location } from '@angular/common';

@Component({
  selector: 'app-camara-ot-dialog',
  templateUrl: './camara-ot-dialog.component.html',
  styleUrls: ['./camara-ot-dialog.component.scss']
})
export class CamaraOtDialogComponent implements OnInit {

  constructor(
    public dialogRef: MatDialogRef<CamaraOtDialogComponent>,
    private formBuilder: FormBuilder,
    private mediaService: MediaService,
    public dialog: MatDialog,
    private userService: UserService,
    private route: ActivatedRoute,
    private router: Router,
     private sanitizer:DomSanitizer,
    private location: Location) { }


  
    Formcamara!: FormGroup;
    
  ngOnInit(): void {
    // this.id = this.route.snapshot.params['id'];
    // Consulta los datos necesarios para el formulario
    //this.initForm();
    this.createForm();


  }

  async initForm() {
    //Busca el registro
    //await this.findFormularioIngreso();
      
  }

  createForm() {
    this.Formcamara = this.formBuilder.group({
      foto: ['']     
    });
    
  }

  onCerrar(): void {
    this.dialogRef.close();
}


onSendPhoto(capturesList: Camara[]) {
  if (capturesList.length === 0) {
    console.log("No Capturo nada nada")
      //this.vehiculoForm.get('fotos').setValue(null);
  } else {
   // console.log("Capturo++" +capturesList[0].dataURL);
    this.dialogRef.close(capturesList[0]);
      //this.vehiculoForm.get('fotos').setValue(capturesList[0].dataURL);
  }
}

}
