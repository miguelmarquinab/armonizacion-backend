package api.ArmonizacionCatastral.Configuracion;

import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.eventusermodel.ReadOnlySharedStringsTable;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import com.google.gson.Gson;

import api.ArmonizacionCatastral.Configuracion.ExcelPredioReaderHandler.DataType;
import api.ArmonizacionCatastral.Model.CargaInformacion.ViaRequest;
import api.ArmonizacionCatastral.Service.ICargaInformacionService;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelViaAsistenteTecnicosReaderHandler extends DefaultHandler {
	
	enum DataType {
        BOOL,
        ERROR,
        FORMULA,
        INLINESTR,
        SSTINDEX,
        NUMBER,
    }
 
	public ExcelViaAsistenteTecnicosReaderHandler(int idCarga, int idDistrito,String idTipoCarga,String comentario,String usuarioRegistro, ReadOnlySharedStringsTable strings, StylesTable styles, ICargaInformacionService cargaInformacionService) {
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
    private String[] rowData = new String[10];
    private boolean isRowEmpty = true;
    List<ViaRequest> batchLista = new ArrayList<>();
	Boolean primerVuelta = true, pendienteLectura = false;
	int contadorRegistros = 0;
	int idCarga , idDistrito;
	String idTipoCarga,  comentario, usuarioRegistro;
	private DataType nextDataType;
	String listaJson = null;
    
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
    	System.out.println("qName: " + qName + " - " + attributes.getValue("r"));
    	
    	if ("inlineStr".equals(qName) || "v".equals(qName)) {
            inCell = true;
            cellValue.setLength(0);
            
         }
    	else if ("c".equals(qName)) {
     		String cellType = attributes.getValue("t");
  
     	 
     		
     		pendienteLectura = true;
     		
    		if ("n".equals(cellType))
                nextDataType = DataType.NUMBER;
    		else if ("b".equals(cellType))
                nextDataType = DataType.BOOL;
            else if ("e".equals(cellType))
                nextDataType = DataType.ERROR;
            else if ("inlineStr".equals(cellType))
                nextDataType = DataType.INLINESTR;
            else if ("s".equals(cellType))
                nextDataType = DataType.SSTINDEX;
            else if ("str".equals(cellType))
                nextDataType = DataType.FORMULA;
            else {
            	 nextDataType = DataType.INLINESTR;
            	 columnCount++;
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
        if ("v".equals(qName)) {
        	String thisStr = null;
        	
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
	                thisStr =   rtsi.toString() ;
	                break;
	
	            case SSTINDEX:
	                String sstIndex = cellValue.toString();
	                try {
	                    int idx = Integer.parseInt(sstIndex);
	                    XSSFRichTextString rtss = (XSSFRichTextString)strings.getItemAt(idx);
	                    thisStr =   rtss.toString()  ;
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
            	
            	ViaRequest registro = new ViaRequest();
				registro.setCodigoVia(rowData[0]);
				registro.setCodigoViaDistrito(rowData[1]);
				registro.setTipoVia(rowData[2]);
				registro.setNombreVia(rowData[3]);
				registro.setSector(rowData[4]);
				registro.setOrigen("A");
 				 
				batchLista.add(registro);
				
				if (batchLista != null && batchLista.size() >= 10 ) {
					listaJson = gson.toJson(batchLista);
					batchLista.clear();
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

        }else if("sheetData".equals(qName) && batchLista.size() >= 1)
        {
        	listaJson = gson.toJson(batchLista);
        	batchLista.clear();
		    cargaInformacionService.cargarArchivo(idCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro,listaJson);
		    listaJson = null;
        }
    }

    public void Limpiar()
    {
    	batchLista.clear();
    	rowData = null;
    	styles = null;
    	strings = null;
    	cargaInformacionService = null;
    	this.gson = null;
    	listaJson = null;
    }
}
