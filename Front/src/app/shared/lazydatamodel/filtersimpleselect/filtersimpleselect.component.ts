import { Component, OnInit, Input } from '@angular/core';
import { FilterController, SmnetDefaultSelector } from '../models/filter.model';
// import { NGXLogger } from 'ngx-logger';

@Component({
  selector: 'app-filtersimpleselect',
  templateUrl: './filtersimpleselect.component.html',
})
export class FiltersimpleselectComponent {

  /*********************************************** PROPIEDADES **************************************************/
  @Input() options: Array<FilterController>;
  @Input() querySelector: string = '';
  @Input() optionSelected: FilterController;
  @Input() filterName: string = '';
  @Input() data: Array<any> = new Array();
  filterSelected: SmnetDefaultSelector;
  optionSelectedValue: any;
  isVisibleValue: boolean = true;


   /*********************************************** CONSTRUCTOR **************************************************/
  constructor( ) { }

 public filteredList = this.data.slice(); 
   /************************************* COMPONENTES DE CICLO DE VIDA *******************************************/
  ngOnDestroy() {
    this.options.forEach(element => {
      if (this.optionSelected.querySelector === element.querySelector) {
        element.filterOptionValue = null;
        element.filterValue = null;
        return;
      }
    });
  }
  ngOnInit(){
    this.filteredList=this.data;
  }

  


  /*********************************************** METODOS **************************************************/
  handleValue() {
    this.optionSelected.filterOptionValue = '';
    this.optionSelected.filterValue = Array<string>();
    if(this.filterSelected !== undefined){
      this.optionSelected.filterOptionValue = this.filterSelected['key'];
      this.isVisibleValue = this.filterSelected['key'] === SmnetDefaultSelector.NONE ? false : true;
      if(this.optionSelectedValue !== undefined) this.optionSelected.filterValue.push( this.optionSelectedValue['code'] );
    }
  }
}
