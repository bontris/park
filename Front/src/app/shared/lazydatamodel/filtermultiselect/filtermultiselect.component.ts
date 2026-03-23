import { Component, OnInit, Input } from '@angular/core';
import { FilterController, SmnetDefaultSelector } from '../models/filter.model';
// import { NGXLogger } from 'ngx-logger';

@Component({
  selector: 'app-filtermultiselect',
  templateUrl: './filtermultiselect.component.html',
})
export class FiltermultiselectComponent {

  /*********************************************** PROPIEDADES **************************************************/
  @Input() options: Array<FilterController>;
  @Input() querySelector: string = "";
  @Input() optionSelected: FilterController;
  @Input() filterName: string = "";
  @Input() data: Array<any> = new Array();
  filterSelected: SmnetDefaultSelector;
  optionSelectedValue: Array<any> = new Array();
  isVisibleValue: boolean = true;


  /*********************************************** CONSTRUCTOR **************************************************/
  constructor(
    // private logger: NGXLogger
    ) { }


  /************************************* COMPONENTES DE CICLO DE VIDA *******************************************/
  ngOnDestroy() {
    // this.logger.debug('****** ngOnDestroy ****** optionSElect ' + JSON.stringify(this.optionSelected));
    // this.logger.debug('****** optionsSelect ****** ' + JSON.stringify(this.options));

    this.options.forEach(element => {
      if (this.optionSelected.querySelector == element.querySelector) {
        element.filterOptionValue = null;
        element.filterValue = null;
        return;
      }
    });
  }


  /*********************************************** METODOS **************************************************/
  handleValue() {
    // this.logger.debug('Metodo handleValue ' + ' OPTIONSELECT ' + ' INPUT ' + JSON.stringify(this.filterSelected));

    this.optionSelected.filterOptionValue = '';
    this.optionSelected.filterValue = Array<string>();
    if (this.filterSelected != undefined) {
      this.optionSelected.filterOptionValue = this.filterSelected['key'];
      this.isVisibleValue = this.filterSelected['key'] == SmnetDefaultSelector.NONE ? false : true;

      for (let item of this.optionSelectedValue) {
        this.optionSelected.filterValue.push(item.code);
      }
    }
  }
}
