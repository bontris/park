/******************************************************************************
 *                          SERVICIOS EN COMUN
 ****************************************************************************/

/******************************************************************************
 *                                  IMPORTS
 *****************************************************************************/
import { environment } from 'environments/environment';
import Swal, { SweetAlertIcon } from 'sweetalert2';
//Importamos FileSaver y XLSX para hacer uso de estas librerias para exportar a excel
import * as FileSaver from 'file-saver';
import * as XLSX from 'xlsx';

/**  Importamos pdfMake y pdfFont para exportar a pdf */
import pdfMake from 'pdfmake/build/pdfmake';
import pdfFonts from 'pdfmake/build/vfs_fonts';
import { FilterController, FilterTypeOptions, ListPageParameter, SmnetDefaultSelector, SmPagination } from '../lazydatamodel/models/filter.model';
import { UserService } from 'app/core/user/user.service';
pdfMake.vfs = pdfFonts.pdfMake.vfs;

/******************************************************************************
 *                         CLASES PARA LOGGINS
 *****************************************************************************/

/**
 * @class LoggingLevel
 * @description Niveles de Logging
 */
export class LoggingLevel {
    public static none = 'none';
    public static verbose = 'verbose';
    public static info = 'info';
    public static warnings = 'warnings';
    public static error = 'error';
    public static debug = 'debug';
}

/**
 * @class Logger
 * @description Clase que implementa el logger para los mensajes en el navegador
 */
export class Logger {
    private  _level: LoggingLevel = environment.loggingLevel;

    private  shouldLog(level: LoggingLevel) {
        if (this._level === LoggingLevel.none) {
            if (level === LoggingLevel.error)
                return (level = LoggingLevel.error);
            return false;
        } else if (this._level === LoggingLevel.error) {
            return (level = LoggingLevel.error);
        } else if (this._level === LoggingLevel.warnings) {
            return (level = LoggingLevel.warnings);
        } else if (this._level === LoggingLevel.info) {
            return (level = LoggingLevel.info);
        } else {
            return true;
        }
    }

     error(message: any, ...optionalParams: any[]) {
        this.log(message, LoggingLevel.error, optionalParams);
    }

     warning(message: any, ...optionalParams: any[]) {
        this.log(message, LoggingLevel.warnings, optionalParams);
    }

     info(message: any, ...optionalParams: any[]) {
        this.log(message, LoggingLevel.info, optionalParams);
    }

     verbose(message: any, ...optionalParams: any[]) {
        this.log(message, LoggingLevel.verbose, optionalParams);
    }

     debug(message: any, ...optionalParams: any[]) {
        this.log(message, LoggingLevel.debug, optionalParams);
    }

     log(
        message: any,
        level = LoggingLevel.debug,
        ...optionalParams: any[]
    ) {
        if (this.shouldLog(level)) {
            //   console.log('si entro en log1' + level);
            switch (level) {
                case LoggingLevel.error:
                    console.error(message, optionalParams);
                    break;
                case LoggingLevel.warnings:
                    console.warn(message, optionalParams);
                    break;
                case LoggingLevel.info:
                    console.info(message, optionalParams);
                    break;
                default:
                    console.debug(message, optionalParams);
            }
        }
    }
}


/******************************************************************************
 *                              CLASE BASE
 *****************************************************************************/

export class Base extends Logger {
    /** Se crea una constante para indicar el tipo de excel */
    private readonly EXCEL_TIPE: string =
        'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; charset=UTF-8';

    /** Se crea constante para indicar el tipo de formato */
    private readonly EXCEL_EXT: string = '.xlsx';

    constructor(
        // public userService: UserService
    ) {
        super();
        // this.params = {};
    }

    /***************************************************************************************************************
    *                         VERIFICA SI TIENE PERMISOS DEL LOCALSTORAGE PARA VER LOS BOTONES
    * *************************************************************************************************************/
    hasPermission(permission: string): boolean {
        console.log('hasPermission :' + permission);
        const user = JSON.parse(localStorage.getItem('listaPermisos'));
        if (user != null && user != undefined) {
            let data= user.includes(permission);
            console.log('hasPermission data:' + data);
            return data;
        }
        return false;
    }


    /***************************************************************************************************************
     *                                          EXPORTAR ARCHIVO A EXCEL
     * *************************************************************************************************************/

    /*************************************************  METODOS ****************************************************/
    exportToExcel(json: any, excelFileName: string): void {
        console.log("exportToExcel",json)
        const worksheet: XLSX.WorkSheet = XLSX.utils.json_to_sheet(json);
        const workbook: XLSX.WorkBook = {
            Sheets: { data: worksheet },
            SheetNames: ['data'],
        };
        const excelBuffer: any = XLSX.write(workbook, {
            bookType: 'xlsx',
            type: 'array',
        });
        this.saveAsExcel(excelBuffer, excelFileName);
    }

    private saveAsExcel(buffer: any, fileName: string): void {
        const data: Blob = new Blob([buffer], { type: this.EXCEL_TIPE });
        FileSaver.saveAs(data, fileName + this.EXCEL_EXT);
    }

    /***************************************************************************************************************
     *                                          EXPORTAR ARCHIVO A PDF
     * *************************************************************************************************************/

    /*************************************************  METODOS ****************************************************/
    exportToPdf(
        json: any,
        styles: any,
        defaultStyle: any,
        images: any,
        pdfFileName: string,
        pageOrientation:string='portrait'
    ): void {
        const documentDefinition = {
            content: json,
            styles: styles,
            defaultStyle: defaultStyle,
            images: images,
            pageOrientation:pageOrientation
        };
        pdfMake.createPdf(documentDefinition).download(pdfFileName);
    }


    /***************************************************************************************************************
     *                                          EXPORTAR ARCHIVO A CSV
     * *************************************************************************************************************/

    /*************************************************  METODOS ****************************************************/
    exportToScv(
        // wb: any,
        // write_opts: any,
        ws: any,
        filename: string
    ): void {
        // XLSX.write(wb, write_opts);
        // XLSX.writeFile(wb, filename, write_opts);
        // XLSX.utils.book_append_sheet(wb, ws, "Sheet1" + new Date().getTime());
        // XLSX.writeFile(wb, filename);
        
        const worksheet: XLSX.WorkSheet = XLSX.utils.table_to_sheet(ws);
        const workbook: XLSX.WorkBook = {
            Sheets: { data: worksheet },
            SheetNames: ['data'],
        };
        const scvBuffer: any = XLSX.write(workbook, {
            bookType: 'xlsx',
            type: 'array',
        });
        this.saveAsExcel(scvBuffer, filename);

        
    }


    /***************************************************************************************************************
     *                                                   FILTROS
     ***************************************************************************************************************/


     /*************************************************  METODOS ****************************************************/

    /**
     * Metodo que se encarga de buscar los datos que corresponden al filtro
     * @param filters el filtro de cada campo a buscar
     * @param pagination valor de la paginacion de la tabla de cada componente
     */
     searchData(
        filters: Array<FilterController>,
        pagination: SmPagination,
        header: any, 
        valueFilter: string = null,
    ) {
        this.log(
            'Metodo searchData ',
            environment.loggingLevelFilter,
            JSON.stringify(filters),
            filters
        );
        const listPageParameter: ListPageParameter = {
            filterList: [],
            pagination: pagination !== undefined ? { ...pagination } : null,
            header: header
            // this.userService.getHeader()
            ,
        };
        let value: string = '';
        for (const item of filters) {
            value = '';
            if (item.filterType !== FilterTypeOptions.MULTIPLESELECT) {
                value = '{"FILTER" : [';
                value = this.buildFilter(item, value);
                value += ']}';
            }

            if (item.filterType === FilterTypeOptions.MULTIPLESELECT) {
                value = '{"FILTER" : [[';
                value = this.buildFilter(item, value);
                value += ']]}';
            }

            listPageParameter.filterList.push({
                field: item.querySelector,
                condition:
                    item.filterOptionValue !== undefined
                        ? item.filterOptionValue
                        : null,
                value: value !== null ? value.toString() : null,
            });
            this.log(
                ' DATA ',
                environment.loggingLevelFilter,
                JSON.stringify(item),
                item.filterOptionValue,
                listPageParameter.filterList
            );
        }

        listPageParameter.filterList.push({
            field: 'FILTER',
            condition: null,
            value: valueFilter,
        });
        return listPageParameter;
    }


    /**
    * Metodo que permite obtener el valor de una propiedad de un objeto ENUMS
    */
    getKeysEnum<T>(enumerator: T) {
        return Object.keys(enumerator).map(key => key as keyof T);
    }

    /**
     * Metodo encargado de construir el filtro por cada tipo, recorre el filtercontroller y va guardando el valor en un string
     * @param filter
     * @param value
     */
    private buildFilter(filter: FilterController, value: string): string {
        if (
            filter.filterValue !== undefined ||
            filter.filterOptionValue !== undefined
        ) {
            for (let i = 0; i < filter.filterValue?.length; i++) {
                value += '"' + filter.filterValue[i] + '"';
                if (
                    filter.filterValue.length > 1 &&
                    i < filter.filterValue.length - 1
                ) {
                    value += ', ';
                }
            }
        }
        return value;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR DE FECHA */
    getDateSelector() {
        let smnetDateSelector = new Map();
        smnetDateSelector.set(SmnetDefaultSelector.BETWEEN, 'Entre');
        smnetDateSelector.set(SmnetDefaultSelector.TODAY, 'Hoy');
        smnetDateSelector.set(SmnetDefaultSelector.YESTERDAY, 'Ayer');
        smnetDateSelector.set(SmnetDefaultSelector.THIS_WEEK, 'Esta semana');
        smnetDateSelector.set(
            SmnetDefaultSelector.LAST_WEEK,
            'La semana pasada'
        );
        smnetDateSelector.set(
            SmnetDefaultSelector.LAST_TWO_WEEKS,
            'Últimas dos semanas'
        );
        smnetDateSelector.set(SmnetDefaultSelector.THIS_MONTH, 'Este mes');
        smnetDateSelector.set(SmnetDefaultSelector.LAST_MONTH, 'El mes pasado');
        smnetDateSelector.set(SmnetDefaultSelector.THIS_YEAR, 'Este año');
        smnetDateSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDateSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR INPUT */
    getInputSelector() {
        // this.logger.debug('Metodo getInputSelector');
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR DE STRING O CARACTERES */
    getStringSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.CONTAINS, 'Contiene');
        smnetDefaultSelector.set(
            SmnetDefaultSelector.NOTCONTAINS,
            'No contiene'
        );
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR QUE SEA ARRAY */
    getArraySelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.ONEORMORE, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR BOOLEANO */
    getBooleanSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR NUMERICO */
    getNumericSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        smnetDefaultSelector.set(
            SmnetDefaultSelector.MORE_THAN_OR_EQUAL,
            'Mayor que o igual'
        );
        smnetDefaultSelector.set(
            SmnetDefaultSelector.LESS_THAN_OR_EQUAL,
            'Menor que o igual'
        );
        smnetDefaultSelector.set(SmnetDefaultSelector.BETWEEN, 'Entre');
        return smnetDefaultSelector;
    }

    /** METODO ENCARGADO DE MAPEAR LA PAGINACION DE LA TABLA */
    getPagination(
        pageIndex: string,
        pageSize: string,
        sortColumn = { direction: 'desc', active: 'id' }
    ): SmPagination {
        let pagination: SmPagination = {
            offset: Number(pageIndex) * Number(pageSize),
            pageNumber: Number(pageIndex),
            pageSize: Number(pageSize),
            sortOrder: sortColumn.direction.toUpperCase(),
            sortField: [sortColumn.active],
        };
        return pagination;
    }


    /**
     * Muestra una alerta en la pantalla
     * @param message Mensaje a mostrar en pantalla
     * @param icon tipo de icono a mostrar (success, error, warning, info, question)
     */
    message(message: string, icon: SweetAlertIcon = 'success') {
        Swal.fire({
            title: message,
            timer: environment.timer,
            icon: icon,
            timerProgressBar: environment.timerProgressBar,
            showCancelButton: environment.showCancelButton,
            showConfirmButton: environment.showConfirmButton,
        });
    }
}

/**
 * @class CustomError
 * @description Clase que implementa el error personalizado
 */
export class CustomError {
    errorCode: string;
    errorDescription: string;
    params: any;
    constructor(errorCode: string, errorDescription: string, ...params) {
        this.params = { ...params };
        this.errorCode = errorCode;
        this.errorDescription = errorDescription;
    }
}
