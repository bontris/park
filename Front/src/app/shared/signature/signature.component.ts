import { ChangeDetectionStrategy, Component, EventEmitter, Input, OnChanges, OnInit, Output, SimpleChanges, ViewChild } from '@angular/core';
import SignaturePad from 'signature_pad';
import { Base } from '../common/common-service.common';
// import { SignaturePad } from 'angular2-signaturepad/signature-pad';
@Component({
    selector: 'app-signature',
    templateUrl: './signature.component.html',
})
export class SignatureComponent extends Base implements OnInit {
    @ViewChild('sPad', { static: true }) signaturePadElement: any;

   signaturePad: any;
   @Input() isUploadSignature: boolean;

   @Output() onSaveSignature = new EventEmitter<any>();

    constructor() {
        super();
    }

    ngOnInit(): void {}

    ngAfterViewInit(): void {
        this.signaturePad = new SignaturePad(
            this.signaturePadElement.nativeElement
        );
    }

    /** Limpia el contenedor de la firma */
    clear() {
        this.signaturePad.clear();
        this.onSaveSignature.emit({
          dataURL: null,
          blob: null,
      });
    }

    /** Elimina el último cambio realizado en la firma la ultima linea realizada */
    undo() {
        const data = this.signaturePad.toData();
        if (data) {
            data.pop(); // Elimina  el último cambio realizado en la firma
            this.signaturePad.fromData(data);
        }
    }
    

    download(dataURL: string, filename: string) {
        // if (
        //     navigator.userAgent.indexOf('Safari') > -1 &&
        //     navigator.userAgent.indexOf('Chrome') === -1
        // ) {
        //     window.open(dataURL);
        // } else {
            // console.log('dataURL', dataURL);
            const blob = this.dataURLToBlob(dataURL);
            // console.log(blob);
            const url = window.URL.createObjectURL(blob);
            // console.log(url);
            const a = document.createElement('a');
            a.href = url;
            a.download = filename;

            // document.body.appendChild(a);
            // a.click();

            // window.URL.revokeObjectURL(url);
        // }
        this.onSaveSignature.emit({
            dataURL: dataURL,
            blob: blob,
        });

    }

    dataURLToBlob(dataURL: string) {
        const parts = dataURL.split(';base64,');
        const contentType = parts[0].split(':')[1];
        const raw = window.atob(parts[1]);
        const rawLength = raw.length;
        const uInt8Array = new Uint8Array(rawLength);
        for (let i = 0; i < rawLength; ++i) {
            uInt8Array[i] = raw.charCodeAt(i);
        }
        return new Blob([uInt8Array], { type: contentType });
    }

    savePNG() {
        if (this.signaturePad.isEmpty()) {
            this.message('Por favor ingrese la firma', 'info');
        } else {
            const dataURL = this.signaturePad.toDataURL();
            this.download(dataURL, 'signature.png');
        }
    }

    saveJPG() {
        if (this.signaturePad.isEmpty()) {
            this.message('Por favor ingrese la firma', 'info');
        } else {
            const dataURL = this.signaturePad.toDataURL('image/jpeg');
            this.download(dataURL, 'signature.jpg');
        }
    }

    saveSVG() {
        if (this.signaturePad.isEmpty()) {
            this.message('Por favor ingrese la firma', 'info');
        } else {
            const dataURL = this.signaturePad.toDataURL('image/svg+xml');
            this.download(dataURL, 'signature.svg');
        }
    }
}
