import {
    AfterViewInit,
    Component,
    ElementRef,
    EventEmitter,
    Input,
    OnChanges,
    OnDestroy,
    OnInit,
    Output,
    SimpleChanges,
    ViewChild,
} from '@angular/core';
import { Base } from '../common/common-service.common';
import { Camara } from '../models/camara.model';

@Component({
    selector: 'app-webcam-snapshot',
    templateUrl: './webcam-snapshot.component.html',
    // styleUrls: ["./webcam-snapshot.component.scss"]
})
export class WebcamSnapshotComponent
    implements OnInit, OnChanges, AfterViewInit, OnDestroy
{
    WIDTH = 750;
    HEIGHT = 750;

    @ViewChild('video')
    public video: ElementRef;

    @ViewChild('canvas')
    public canvas: ElementRef;

    facingMode: boolean = true;

    captures: Camara[] = [];
    error: any;
    isCaptured: boolean = false;
    viewPhoto: boolean = false;

    width: number;
    height: number;
    isChangeFacingMode: boolean = true;

    minWidth: number;
    maxWidth: number;
    idealWidth: number;

    minHeight: number;
    maxHeight: number;
    idealHeight: number;

    widthDraw: number;
    heightDraw: number;

    isVisibleCanvas: boolean = false;


    @Output() onSendPhoto = new EventEmitter<any>();

    ngOnInit(): void {
        console.log('ngOnInit');
        

       
        this.resolutionDevices();
      

        // this.minHeight = this.height - 100;
        // this.idealHeight = this.height - 50;
        // this.maxHeight = this.height;

        // if (window.matchMedia('@media (min-width: 576px)').matches) {
        //     alert('Es un dispositivo móvil');
        //     console.log('Es un dispositivo móvil @media (min-width: 576px)');
        //     this.width = Math.floor(screen.width * scale * 0.8);
        //     this.height = Math.floor(screen.width * scale * 0.8);
        // } else if (window.matchMedia('@media (min-width: 768px)').matches) {
        //     alert('Es un dispositivo móvil grande');
        //     console.log('Es un dispositivo móvil grande @media (min-width: 768px)');
        // } else if (window.matchMedia('@media (min-width: 992px)').matches) {
        //     this.isChangeFacingMode = false;
        //     alert('Es un dispositivo móvil grande');
        //     console.log('Es un dispositivo móvil grande @media (min-width: 992px)');
        // } else if (window.matchMedia('@media (min-width: 1200px)').matches) {
        //     alert('Es un dispositivo de escritorio');
        //     console.log('Es un dispositivo de escritorio @media (min-width: 1200px)');
        //     this.isChangeFacingMode = false;
        // } else {  
        //     alert('Entra en sino');
        //     console.log('Entra en sino');
        // }

        console.log('isChangeFacingMode -> ' + this.isChangeFacingMode);
    }

    resolutionDevices() {
        console.log('resolutionDevices');
        
        const scale = window.devicePixelRatio;
        if ( window.screen.width < 768 ) {
            // alert('Es un dispositivo móvil : ' + window.screen.width);
            // console.log('Es un dispositivo móvil');
            this.minWidth = 490;
            this.idealWidth = 750;
            this.maxWidth = 760;

            this.width = screen.width ;
            this.height = 750;

            this.widthDraw =  this.width ;
            this.heightDraw = Math.floor( this.height * 0.5);
            // this.width = Math.floor(screen.width * scale * 0.8);
            // this.height = Math.floor(screen.width * scale * 0.8);
        } else if ( window.screen.width >= 768 && window.screen.width < 992 ) {
            // alert('Es un dispositivo de tablet : ' + window.screen.width);
            // console.log('Es un dispositivo de tablet');
            this.minWidth = 768;
            this.idealWidth = 850;
            this.maxWidth = 990;
            this.width = Math.floor(screen.width * scale * 0.9);
            this.height = Math.floor(screen.width * scale * 0.9);

            this.heightDraw = Math.floor( this.height * 0.6);


        } else if ( window.screen.width >= 992 && window.screen.width < 1200 ) {
            // alert('Es un dispositivo móvil grande : ' + window.screen.width);
            // console.log('Es un dispositivo móvil grande');
            this.minWidth = 992;
            this.idealWidth = 1150;
            this.maxWidth = 1200;

            this.width = window.screen.width * 0.8;
            this.height = window.screen.height;

            this.widthDraw = Math.floor( this.width * 0.6 );
            this.heightDraw = Math.floor( this.height * 0.8);
            this.isChangeFacingMode = false;
        } else if ( window.screen.width >= 1200 ) {
            // alert('Es un dispositivo de escritorio  : ' + window.screen.width); 
            // this.isChangeFacingMode = false;
            console.log('Es un dispositivo de escritorio');
            this.minWidth = 1200;
            this.idealWidth = window.screen.width *0.8;
            this.maxWidth = window.screen.width ;

            this.width = Math.floor( window.screen.width * 0.8 );
            this.height = Math.floor( window.screen.height * 0.8 );

            this.widthDraw = Math.floor( this.width * 0.5);
            this.heightDraw = Math.floor( this.height * 0.5);
            this.isChangeFacingMode = false;
        }

        this.minHeight = this.height - 100;
        this.idealHeight = this.height - 50;
        this.maxHeight = this.height;
    }

    ngOnChanges(changes: SimpleChanges): void {
        console.log('ngOnChanges');
    }

    async ngAfterViewInit() {
        this.setupDevices();
    }

    facingModeStatus(): boolean {
        this.facingMode = !this.facingMode;
        this.stopStream();
        this.setupDevices();
        return this.facingMode;
    }

    ngOnDestroy() {
        console.log('ngOnDestroy');
        this.stopStream();
        this.isCaptured = false;
        this.isVisibleCanvas = false;
        console.log('Video -> ' + this.video);
        if (this.video) {
            this.video.nativeElement.srcObject = null;
        }
    }

    stopStream() {
        if (
            this.video &&
            this.video.nativeElement &&
            this.video.nativeElement.srcObject
        ) {
            this.video.nativeElement.srcObject.getTracks().forEach((track) =>  {
                track.stop();
            });
        }
    }

    async setupDevices() {
        if (navigator.mediaDevices && navigator.mediaDevices.getUserMedia) {
            try {
                console.log('setupDevices----> Width ---> minWidth' + this.minWidth + ' idealWidth' + this.idealWidth + ' maxWidth' + this.maxWidth);
                console.log('setupDevices----> Height ---> minHeight' + this.minHeight + ' idealHeight' + this.idealHeight + ' maxHeight' + this.maxHeight);
                // alert('setupDevices----> w: ' + this.width + ' h: ' + this.height);
                const stream = await navigator.mediaDevices.getUserMedia({
                    video: { 
                        width: this.width, 
                        // height: this.height,
                        facingMode: this.facingMode ? 'environment' :'user',
                        
                    
                    } 
                    // {
                    //     facingMode: /*this.facingMode ? */'environment' /*: 'user'*/,
                    //     // frameRate: { ideal: 10, max: 15 },
                    //     // width: 570,
                    //     height: this.height,
                    //     width: this.width //{ min: this.minWidth, max: this.maxWidth },
                    //     // height: { min: this.minHeight, max: this.maxHeight, ideal: this.idealHeight }
                    // },
                    // peerIdentity: 'peerIdentity',
                    // audio: false,
                    // preferCurrentTab: true,
                });
                if (stream) {
                    this.video.nativeElement.srcObject = stream;
                    this.video.nativeElement.play();
                    this.error = null;
                } else {
                    this.error = 'El dispositivo no tiene salida de video';
                }
            } catch (e) {
                this.error = e;
            }
        }
    }

    capture() {
        this.isCaptured = true;
        this.isVisibleCanvas = true;
                /** */
this.widthDraw=800
this.heightDraw=600
        /** */
        this.drawImageToCanvas(this.video.nativeElement);
        let dataUrl = this.canvas.nativeElement.toDataURL();
        let blob = this.dataURLToBlob(dataUrl);
        

        this.captures.push({ dataURL: dataUrl, blob: blob });
        if (this.captures.length > 0) {
            this.onSendPhoto.emit(this.captures);
            this.stopStream();
        }
    }

    removeCurrent() {
        this.isCaptured = false;
        this.isVisibleCanvas = false;
    }

    removePhoto(idx: number) {
        this.captures.splice(idx, 1);
        this.isCaptured = false;
        this.canvas.nativeElement
            .getContext('2d')
            .clearRect(0, 0, this.width, this.height);
        if (this.captures.length === 0) {
            this.viewPhoto = false;
            this.onSendPhoto.emit(this.captures);
            this.setupDevices();
        }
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

    setPhoto(idx: number) {
        this.isCaptured = true;
        this.isVisibleCanvas = true;
        this.viewPhoto = true;
        var image = new Image();
        image.src = this.captures[idx].dataURL;
        this.drawImageToCanvas(image);
    }

    drawImageToCanvas(image: any) {
        // alert('drawImageToCanvas: w->' + this.widthDraw + ' h->' + this.heightDraw);
        this.canvas.nativeElement
            .getContext('2d')
            .drawImage(image, 0, 0, this.widthDraw, this.heightDraw);
    }

    sendPhoto() {
        if (this.captures.length > 0) {
            this.onSendPhoto.emit(this.captures);
        } else {
            this.onSendPhoto.emit(null);
        }
    }
}
