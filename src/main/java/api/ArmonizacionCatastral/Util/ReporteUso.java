package api.ArmonizacionCatastral.Util;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoResponse;

public class ReporteUso {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteUso(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("USO");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        createCellString(row, 0, "CODIGO DE USO", style);
        createCellString(row, 1, "NOMBRE USO", style);
        createCellString(row, 2, "ESTADO PROCESO", style);
        createCellString(row, 3, "ESTADO REGISTRO", style);
        createCellString(row, 4, "OBSERVACIONES", style);
    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<UsoResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<UsoResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {
            UsoResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getCodigoUso());
            row.createCell(1).setCellValue(record.getDescripcionUso());
            //row.createCell(2).setCellValue(record.gete());
            //row.createCell(3).setCellValue(record.getObservacionesReporte());
            //row.createCell(3).setCellValue(record.getObservacionesReporte());
        }
    return contador ;
}
public void FinalizarExcel() throws   IOException {
 
		FileOutputStream outputStream = new FileOutputStream(this.rutaArchivo);
		try  {
			workbook.write(outputStream);
		}catch (Exception e) {
			outputStream.close();
			workbook.close();
	    	workbook.dispose();
			System.out.println(e);
		}finally {
			outputStream.close();
			workbook.close();
	    	workbook.dispose();
		} 
	}

}
