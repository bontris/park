import { Injectable } from '@angular/core';

//Importamos FileSaver y XLSX para hacer uso de estas librerias para exportar a excel
import * as FileSaver from "file-saver";
import * as XLSX from "xlsx";

/**  Importamos pdfMake y pdfFont para exportar a pdf */
import pdfMake from 'pdfmake/build/pdfmake';
import pdfFonts from 'pdfmake/build/vfs_fonts';
pdfMake.vfs = pdfFonts.pdfMake.vfs;

@Injectable({
  providedIn: 'root'
})
export class ExportService {

  /** Se crea una constante para indicar el tipo de excel */
  private readonly EXCEL_TIPE: string = 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; charset=UTF-8';

  /** Se crea constante para indicar el tipo de formato */
  private readonly EXCEL_EXT: string = '.xlsx';


  constructor() { }

   /***************************************************************************************************************
   *                                          EXPORTAR ARCHIVO A EXCEL
   * *************************************************************************************************************/

  /*************************************************  METODOS ****************************************************/
  exportToExcel(json: any, excelFileName: string): void {
    const worksheet: XLSX.WorkSheet = XLSX.utils.json_to_sheet(json);
    const workbook: XLSX.WorkBook = {
      Sheets: { 'data': worksheet },
      SheetNames: ['data']
    };
    const excelBuffer: any = XLSX.write( workbook, { bookType: 'xlsx', type: 'array' } );
    this.saveAsExcel(excelBuffer, excelFileName);
  }

  private saveAsExcel(buffer: any, fileName: string): void {
    const data: Blob = new Blob( [buffer], { type: this.EXCEL_TIPE } );
    FileSaver.saveAs(data, fileName + this.EXCEL_EXT);
  }

   /***************************************************************************************************************
   *                                          EXPORTAR ARCHIVO A PDF
   * *************************************************************************************************************/

  /*************************************************  METODOS ****************************************************/
  exportToPdf(json: any, styles: any, defaultStyle: any, images: any, pdfFileName: string): void {
    const documentDefinition = { content:  json , styles: styles, defaultStyle: defaultStyle, images: images };
    pdfMake.createPdf(documentDefinition).download(pdfFileName);
  }

}
