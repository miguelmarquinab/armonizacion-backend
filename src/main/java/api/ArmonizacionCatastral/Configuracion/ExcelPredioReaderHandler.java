package api.ArmonizacionCatastral.Configuracion;

import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackageAccess;
import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.eventusermodel.ReadOnlySharedStringsTable;
import org.apache.poi.xssf.eventusermodel.XSSFReader;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.springframework.beans.factory.annotation.Autowired;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import com.google.gson.Gson;

import api.ArmonizacionCatastral.Model.CargaInformacion.PredioUrbanoRequest;
import api.ArmonizacionCatastral.Service.ICargaInformacionService;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelPredioReaderHandler extends DefaultHandler {
	
	enum DataType {
        BOOL,
        ERROR,
        FORMULA,
        INLINESTR,
        SSTINDEX,
        NUMBER,
    }
 
	public ExcelPredioReaderHandler(int idCarga, int idDistrito,String idTipoCarga,String comentario,String usuarioRegistro, ReadOnlySharedStringsTable strings, StylesTable styles, ICargaInformacionService cargaInformacionService) {
		this.idCarga = idCarga;
		this.idDistrito = idDistrito;
		this.idTipoCarga = idTipoCarga;
		this.comentario = comentario;
		this.usuarioRegistro = usuarioRegistro;
		this.strings = strings; 
		this.styles = styles;
		this.cellValue = new StringBuffer();
		this.formatter = new DataFormatter();
		this.gson = new Gson();
		this.cargaInformacionService = cargaInformacionService;
	}

	private ICargaInformacionService cargaInformacionService;
	
	private final DataFormatter formatter;
	private ReadOnlySharedStringsTable strings;
	private StylesTable styles;
	private short formatIndex;
    private String formatString;
    private Gson gson;
    private boolean inCell;
    private StringBuffer cellValue;
    private int columnCount = 0;
    private String[] rowData = new String[36];
    private boolean isRowEmpty = true;
    List<PredioUrbanoRequest> batchPredio = new ArrayList<>();
    Boolean primerVuelta = true;
	int contadorRegistros = 0;
	int idCarga , idDistrito;
	String idTipoCarga,  comentario, usuarioRegistro;
	private DataType nextDataType;
	String listaJson = null;
    
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
    	if ("inlineStr".equals(qName) || "v".equals(qName)) {
            inCell = true;
            cellValue.setLength(0);
        }
    	else if ("c".equals(qName)) {
    		nextDataType = DataType.NUMBER;
    		String cellType = attributes.getValue("t");
    		String cellStyleStr = attributes.getValue("s");

     
    		if ("b".equals(cellType))
                nextDataType = DataType.BOOL;
            else if ("e".equals(cellType))
                nextDataType = DataType.ERROR;
            else if ("inlineStr".equals(cellType))
                nextDataType = DataType.INLINESTR;
            else if ("s".equals(cellType))
                nextDataType = DataType.SSTINDEX;
            else if ("str".equals(cellType))
                nextDataType = DataType.FORMULA;
            else if (cellStyleStr != null) {
            	 int styleIndex = Integer.parseInt(cellStyleStr);
                 XSSFCellStyle style = styles.getStyleAt(styleIndex);
                 this.formatIndex = style.getDataFormat();
                 this.formatString = style.getDataFormatString();
                 if (this.formatString == null)
                     this.formatString = BuiltinFormats.getBuiltinFormat(this.formatIndex);
            }
    	}
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (inCell) {
            cellValue.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
   	 String thisStr = null;
        if ("v".equals(qName)) {        	 
        	switch (nextDataType) {
	            case BOOL:
	                char first = cellValue.charAt(0);
	                thisStr = first == '0' ? "FALSE" : "TRUE";
	                break;
	            case ERROR:
	                thisStr = "\"ERROR:" + cellValue.toString() + '"';
	                break;
	
	            case FORMULA:
	                thisStr =  cellValue.toString()  ;
	                break;
	
	            case INLINESTR:
	                XSSFRichTextString rtsi = new XSSFRichTextString(cellValue.toString());
	                thisStr =  rtsi.toString()  ;
	                break;
	
	            case SSTINDEX:
	                String sstIndex = cellValue.toString();
	                try {
	                    int idx = Integer.parseInt(sstIndex);
	                    XSSFRichTextString rtss = (XSSFRichTextString)strings.getItemAt(idx);
	                    thisStr =  rtss.toString()  ;
	                }
	                catch (NumberFormatException ex) {
	                    System.out.print("Failed to parse SST index '" + sstIndex + "': " + ex.toString());
	                }
	                break;
	
	            case NUMBER:
	                String n = cellValue.toString();
	                if (this.formatString != null)
	                    thisStr = formatter.formatRawCellContents(Double.parseDouble(n), this.formatIndex, this.formatString);
	                else
	                    thisStr = n;
	                break;
	
	            default:
	                thisStr = "(TODO: Unexpected type: " + nextDataType + ")";
	                break;
	        }
           
            rowData[columnCount] = thisStr;
            columnCount++;
            isRowEmpty = false;
        } else if ("row".equals(qName)) {
        	contadorRegistros++;
        	 
           
            if (!isRowEmpty  && contadorRegistros > 8) {
            	
            	PredioUrbanoRequest registro = new PredioUrbanoRequest();
 				registro.setCodigoContribuyente(rowData[0]);
 				registro.setCodigoPredio(rowData[1]);
 				registro.setCodigoVia(rowData[2]);
 				registro.setTipovia(rowData[3]);
 				registro.setNombreVia(rowData[4]);
 				registro.setNumero(rowData[5]);
 				registro.setInterior(rowData[6]);
 				registro.setManzana(rowData[7]);
 				registro.setLote(rowData[8]);
 				registro.setCodigoHabilitacionUrbana(rowData[9]);
 				registro.setTipoHabilitacionUrbana(rowData[10]);
 				registro.setDescripcionHabilitacionUrbana(rowData[11]);
 				registro.setCondicionPredio(rowData[12]);
 				registro.setFechaAdquisicion(rowData[13]);
 				registro.setCodigoUso(rowData[14]);
 				registro.setDescripcionUso(rowData[15]);
 				registro.setTipoPredio(rowData[16]);
 				registro.setCondicionPropietario(rowData[17]);
 				registro.setPorcentajeCondomino(rowData[18]);
 				registro.setAreaTerreno(rowData[19]);
 				registro.setAreaTerrenoComun(rowData[20]);
 				registro.setArancel(rowData[21]);
 				registro.setValorTerreno(rowData[22]);
 				registro.setAreaConstruida(rowData[23]);
 				registro.setAreaConstruidaComun(rowData[24]);
 				registro.setValorAreaConstruida(rowData[25]);
 				registro.setValorOtrasInstalaciones(rowData[26]);
 				registro.setValorPredio(rowData[27]);
 				
				batchPredio.add(registro);
				if (batchPredio != null && batchPredio.size() >= 1000 ) {
					listaJson = gson.toJson(batchPredio);
					batchPredio.clear();
  					cargaInformacionService.cargarArchivo(idCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro,listaJson);
 					if(primerVuelta.equals(true)) {
 						Integer idCargaNuevo = 0;
 						idCarga = idCargaNuevo;
 					}
 					primerVuelta.equals(false);
 					listaJson = null;
				}

                isRowEmpty = true;
                columnCount = 0;
            }
            for (int i = 0; i < rowData.length; i++) {
            	rowData[i] = null;
			}
        	columnCount = 0;
        }else if("sheetData".equals(qName) && batchPredio.size() >= 1)
        {
        	listaJson = gson.toJson(batchPredio);
        	batchPredio.clear();
		    cargaInformacionService.cargarArchivo(idCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro,listaJson);
		    listaJson = null;
        }
    }

    public void Limpiar()
    {
    	batchPredio.clear();
    	rowData = null;
    	styles = null;
    	strings = null;
    	cargaInformacionService = null;
    	this.gson = null;
    	listaJson = null;
    }
}
