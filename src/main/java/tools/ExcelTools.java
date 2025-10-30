package tools;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import database.OrdenCargaDAO;
import entities.Chofer;
import entities.OrdenCarga;
import entities.Usuario;
import entities.beans.CartaPorte;

public class ExcelTools {

	public ExcelTools() {
		// TODO Auto-generated constructor stub
	}

	
	public final void CrearCartaPorte(HttpServletRequest req, HttpServletResponse res, OrdenCarga o, Chofer ch, Usuario usuario) throws IOException {
		
		List<CartaPorte> envios = new ArrayList<CartaPorte>();
		OrdenCargaDAO oD = new OrdenCargaDAO();
		
		res.setContentType("application/vnd.ms-excel");
		res.setHeader("Content-Disposition", "attachment;filename=" + o.getCodigoordencarga() + ".xlsx");
		
		envios=oD.CargarCartaPorte(usuario,o.getCodigoordencarga());
		
		//Creacion de la planilla Excel
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("DetalleEnvio");
		
		//Header
		
		int rowNo=0;
		int cellNum=0;
		
		XSSFRow row=sheet.createRow(rowNo++);
		Cell cell=row.createCell(1);
		cell.setCellValue("DESPACHO NRO:");
		cell=row.createCell(2);
		cell.setCellValue(o.getCodigoordencarga());

		
		row=sheet.createRow(rowNo++);
		
		cell=row.createCell(1);
		cell.setCellValue("Tractor Marca:");
		cell=row.createCell(2);
		cell.setCellValue(o.getMarca());

		row=sheet.createRow(rowNo++);
		
		cell=row.createCell(1);
		cell.setCellValue("Dominio:");
		cell=row.createCell(2);
		cell.setCellValue(o.getPatente());
		
		row=sheet.createRow(rowNo++);
		
		cell=row.createCell(1);
		cell.setCellValue("Acoplado:");
		cell=row.createCell(2);
		cell.setCellValue(o.getPatentesemi());
		
		row=sheet.createRow(rowNo++);
		
		cell=row.createCell(1);
		cell.setCellValue("Datos Chofer:");
		cell=row.createCell(2);
		cell.setCellValue(ch.getApellido() + ", " + ch.getNombre());
		
		row=sheet.createRow(rowNo++);
		
		cell=row.createCell(1);
		cell.setCellValue("DNI:");
		cell=row.createCell(2);
		cell.setCellValue(ch.getNroRegistro());
		
		//Cabecera del Detalle
		
		XSSFRow row6=sheet.createRow(rowNo++);
		
		cell=row6.createCell(1);
		cell.setCellValue("ITEM");
		cell=row6.createCell(2);
		cell.setCellValue("REMITENTE");
		cell=row6.createCell(3);
		cell.setCellValue("BULTOS");
		cell=row6.createCell(4);
		cell.setCellValue("KG.");
		cell=row6.createCell(5);
		cell.setCellValue("VALOR $");
		cell=row6.createCell(6);
		cell.setCellValue("COMPROBANTE");
		cell=row6.createCell(7);
		cell.setCellValue("MERCADERIA/DETALLE");
		cell=row6.createCell(8);
		cell.setCellValue("DESTINATARIO");
		cell=row6.createCell(9);
		cell.setCellValue("LOCALIDAD");
		cell=row6.createCell(10);
		cell.setCellValue("NRO. SERVICIO");
		
		
		
		
		Double sumPeso = 0d;
		Double sumValorDeclarado = 0d;
		Double sumMontoSeguro = 0d;
		Double sumCantBultos = 0d;
		int x=0;
		for (CartaPorte item : envios) {
			int colNo=1;
			XSSFRow rowCuerpo=sheet.createRow(rowNo++);
			
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(x++);
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getNombreClienteRemite());
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getCantBultos());
			sumCantBultos = sumCantBultos + item.getCantBultos();
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getPesoTotal());
			sumPeso = sumPeso + item.getPesoTotal();
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getValorDeclaradoTotal());
			sumValorDeclarado = sumValorDeclarado + item.getValorDeclaradoTotal();
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getNroDocumento());
			//sumMontoSeguro = sumMontoSeguro + item.getMontoSeguroTotal();
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getDescripcion());
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getNombreClienteDestino());
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getLocalidad());
			cell = rowCuerpo.createCell(colNo++);
			cell.setCellValue(item.getNroServicio());
		} 
		
		XSSFRow rowCuerpo=sheet.createRow(rowNo++);
		cell = rowCuerpo.createCell(1);
		cell.setCellValue("TOTALES:");
		
		cell = rowCuerpo.createCell(3);
		cell.setCellValue(sumCantBultos);
		cell = rowCuerpo.createCell(4);
		cell.setCellValue(sumPeso);
		cell = rowCuerpo.createCell(5);
		cell.setCellValue(sumValorDeclarado);
		cell = rowCuerpo.createCell(6);
		cell.setCellValue(sumMontoSeguro);
		
		
		wb.write(res.getOutputStream());
		wb.close();
		return;
		
	}
}
