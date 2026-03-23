import { Component, Input, OnInit } from '@angular/core';
import { Base } from 'app/shared/common/common-service.common';

@Component({
  selector: 'app-countdowntimer',
  templateUrl: './countdowntimer.component.html',
  styleUrls: ['./countdowntimer.component.scss']
})
export class CountdowntimerComponent extends Base  {

  constructor() 
  { 
    super()
  }

  @Input() fecha1: string;
  @Input() fecha2: string;
  @Input() contadorInicial:boolean
  countdown: string="";
  dias:string="";
  horas:string="";
  minutos:string="";
  segundos:string="";
  mensaje:string=""
  finalizoTiempo:boolean=false;


  ngOnChanges(){

   
    console.log("inciarConteo countdowntimer::"+this.fecha1)
    console.log("inciarConteo countdowntimer2::"+this.fecha2)
    let conteo=0
    let startDate = new Date(this.fecha1).getTime();
    let endDate = new Date(this.fecha2).getTime();

    let myInterval=setInterval(() => {
     

      let remainingTime = endDate - (startDate+(conteo*1000));

      if(remainingTime>0){
      //console.log("onchangeDate:::remainingTime",remainingTime)
      let days = Math.floor(remainingTime / (1000 * 60 * 60 * 24));
      let hours = Math.floor((remainingTime % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
      let minutes = Math.floor((remainingTime % (1000 * 60 * 60)) / (1000 * 60));
      let seconds = Math.floor((remainingTime % (1000 * 60)) / 1000);

      this.countdown = `Quedan ${days} Dias, ${hours} Horas, ${minutes} Minutos, ${seconds} Segundos para cumplir con la fecha limite`;
      this.dias=days.toString();
      this.horas=hours.toString();
      this.minutos=minutes.toString();
      this.segundos=seconds.toString();


      conteo++
      //console.log("onchangeDate:::",this.countdown)
     // console.log("conteo:::",conteo)
    }else if(remainingTime<=0 && this.fecha1!=undefined && this.fecha2!=undefined){
      this.countdown ="Se ha terminado el tiempo limite"
      clearInterval(myInterval);
      this.dias='0';
      this.horas='0';
      this.minutos='0';
      this.segundos='0';
      this.finalizoTiempo=true
      this.mensaje="El tiempo límite para la atención ha terminado"

    }
    }, 1000);


  }


}


