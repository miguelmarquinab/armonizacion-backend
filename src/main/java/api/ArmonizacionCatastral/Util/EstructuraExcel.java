/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Util;

import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

public class EstructuraExcel {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;
    private String tipoArchivo;

    public EstructuraExcel(String rutaArchivo, String tipoArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.tipoArchivo = tipoArchivo;
        workbook = new SXSSFWorkbook();
        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("EstructuraExcel");

        Row row = sheet.createRow(7);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.BLACK.index);
        style.setFont(font);

        switch (tipoArchivo) {
            //VIA
            case "0001": {
                createCellString(row, 0, "Código de Via", style);
                createCellString(row, 1, "Nombre de Via", style);
                createCellString(row, 2, "Tipo de Via", style);
                createCellString(row, 3, "Cuadra", style);
                createCellString(row, 4, "Lado", style);
                createCellString(row, 5, "Sector", style);
                createCellString(row, 6, "Manzana", style);
                break;
            }
            //CONTRIBUYENTE
            case "0002": {
                createCellString(row, 0, "Código Contribuyente", style);
                createCellString(row, 1, "Apellido Paterno", style);
                createCellString(row, 2, "Apellido Materno", style);
                createCellString(row, 3, "Nombres", style);
                createCellString(row, 4, "Razón Social", style);
                createCellString(row, 5, "Tipo Documento", style);
                createCellString(row, 6, "Nro. Documento", style);
                createCellString(row, 7, "Domicilo Fiscal", style);
                createCellString(row, 8, "Genero", style);
                createCellString(row, 9, "Telefono", style);
                createCellString(row, 10, "Correo", style);

                break;
            }
            //PREDIO
            case "0003": {
                createCellString(row, 0, "Código Contribuyente", style);
                createCellString(row, 1, "Código Predio", style);
                createCellString(row, 2, "Codigo de via", style);
                createCellString(row, 3, "Tipo de via", style);
                createCellString(row, 4, "Nombre de la via", style);
                createCellString(row, 5, "Numero", style);
                createCellString(row, 6, "Interior", style);
                createCellString(row, 7, "Manzana", style);
                createCellString(row, 8, "Lote", style);
                createCellString(row, 9, "Codigo Habilitación Urbana", style);
                createCellString(row, 10, "Tipo Habilitacion Urbana", style);
                createCellString(row, 11, "Descripcion Habilitación Urbana", style);
                createCellString(row, 12, "Condición predio", style);
                createCellString(row, 13, "Fecha Adquisición", style);
                createCellString(row, 14, "Código uso", style);
                createCellString(row, 15, "Descripcion del Uso", style);
                createCellString(row, 16, "Tipo predio", style);
                createCellString(row, 17, "Condición propiedad", style);
                createCellString(row, 18, "% Condomino", style);
                createCellString(row, 19, "Área terreno", style);
                createCellString(row, 20, "Área terreno Común", style);
                createCellString(row, 21, "Arancel", style);
                createCellString(row, 22, "Valor Terreno", style);
                createCellString(row, 23, "Área construida", style);
                createCellString(row, 24, "Area construida Común", style);
                createCellString(row, 25, "Valor Área Construida", style);
                createCellString(row, 26, "Valor Otras Instalaciones", style);
                createCellString(row, 27, "Valor Predio", style);

                break;
            }
            //CONSTRUCCIONES
            case "0004": {
                createCellString(row, 0, "Código Contribuyente", style);
                createCellString(row, 1, "Código Predio", style);
                createCellString(row, 2, "Nivel", style);
                createCellString(row, 3, "Año Construccion", style);
                createCellString(row, 4, "Clasificación construcción", style);
                createCellString(row, 5, "Material Predominante", style);
                createCellString(row, 6, "Estado de Conservación", style);
                createCellString(row, 7, "Muros y Columnas", style);
                createCellString(row, 8, "Techos", style);
                createCellString(row, 9, "Pisos", style);
                createCellString(row, 10, "Puertas y Ventanas", style);
                createCellString(row, 11, "Revestimientos", style);
                createCellString(row, 12, "Baños", style);
                createCellString(row, 13, "Instalaciones eléctricas y sanitarias", style);
                createCellString(row, 14, "Área Construida Propia", style);
                createCellString(row, 15, "Área Construida Comun", style);
                createCellString(row, 16, "Valor Unitario", style);
                createCellString(row, 17, "Incremento 5%", style);
                createCellString(row, 18, "% Depreciación", style);
                createCellString(row, 19, "Valor Unitario Depreciado", style);
                createCellString(row, 20, "Valor Total Nivel", style);
                createCellString(row, 21, "% Área Común", style);

                break;
            }
            //MAESTRO DE OBRAS COMPLEMENTARIAS
            case "0009": {
                createCellString(row, 0, "Código Obras Complementarias", style);
                createCellString(row, 1, "Descripcion Obras Complementarias", style);
                createCellString(row, 2, "Unidad de Medida", style);
                createCellString(row, 3, "Valor S/.", style);
                break;
            }
            //PREDIO - MAESTRO DE OBRAS COMPLEMENTARIAS
            case "0010": {
                createCellString(row, 0, "Código Contribuyente", style);
                createCellString(row, 1, "Código Predio", style);
                createCellString(row, 2, "Código Obras Complementarias", style);
                createCellString(row, 3, "Descripcion Obras Complementarias", style);
                createCellString(row, 4, "Metraje de Obras Complementarias", style);
                break;
            }
 
            default:
                throw new AssertionError();
        }

    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public void FinalizarExcel() throws IOException {

        FileOutputStream outputStream = new FileOutputStream(this.rutaArchivo);
        try {
            workbook.write(outputStream);
        } catch (Exception e) {
            outputStream.close();
            workbook.close();
            workbook.dispose();
            System.out.println(e);
        } finally {
            outputStream.close();
            workbook.close();
            workbook.dispose();
        }
    }

}
