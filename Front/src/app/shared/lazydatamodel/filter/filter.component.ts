import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { Base } from 'app/shared/common/common-service.common';
import { FilterController } from '../models/filter.model';

@Component({
    selector: 'app-filter',
    templateUrl: './filter.component.html',
})
export class FilterComponent {
    
    /** Titulo del encabezado de la tabla */
    @Input() title: string;
    /** Indica si se muestra el botón de crear en la tabla */
    @Input() isCAnBeCreated: boolean;
    /** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
    @Input() filters = new Array<FilterController>();
    /** Metodo encargado de realizar la busqueda de los filtros */
    @Output() onSearch = new EventEmitter<any>();
    /** Metodo encargado de realizar la descarga del archivo en Excel */
    @Output() onExcel = new EventEmitter<any>();
    /** Metodo encargado de realizar la importación */
    @Output() onImport = new EventEmitter<any>();
    /** Metodo encargado de realizar la descarga del archivo en PFD */
    @Output() onPFD = new EventEmitter<any>();
    /** Metodo encargado de realizar la creacion de un registro */
    @Output() onCreate = new EventEmitter<any>();
    /** Valor del  filtro de busqueda este corresponde al input */
    valueFilter: string=null;
    @Output() onFilterValue = new EventEmitter<any>();
    /** Mostrar el contenedor del filtro dinamico */
    filterIsVisible: boolean = false;
    /** Muestra el botón para exportar Excel y PDF */
    @Input() isExportData: boolean;
    /** Muestra el botón para exportar CSV */
    @Input() isExportCsv: boolean = false;
    /** Muestra el botón para importar */
    @Input() isImport: boolean = false;
    /** Metodo encargado de realizar la descarga del archivo en CSV */
    @Output() onCsv = new EventEmitter<any>();

     /**Para visualziar filtros dinamico */
     @Input() isFilterDinamic: boolean = true;



    constructor() {}

    /** Metodo encargado de exportar la data a Excel */
    exportAsExcel(): void {
        this.onExcel.emit();
    }

    /** Metodo encargado de importar los datos */
    import(): void {
        this.onImport.emit();
    }

    /** Metodo encargado de exportar la data en archivo PDF */
    exportAsPdf() {
        this.onPFD.emit();
    }
    
    /**  Metodo encargado de exportar la data en archivo CSV */
    exportAsCsv() {
        this.onCsv.emit();
    }

    /** Metodo encargado de realizar la busqueda del filtro */
    search() {
        this.onSearch.emit();
    }

    create() {
        this.onCreate.emit();
    }

    eventFilter( valueFilter: any) { 
        // this.onFilterValue= valueFilter;
        console.log('valueFilter:: '+ valueFilter);
        this.onFilterValue.emit(valueFilter);
        // return this.valueFilter;
    }
}
