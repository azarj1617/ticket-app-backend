package com.webapp.java.controllers;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.webapp.java.controllers.DTOModels.TicketPrint;
import com.webapp.java.controllers.DTOModels.TicketPrintList;

import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperReportsContext;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.fonts.SimpleFontExtensionHelper;

@RestController
public class CommonController {
	@GetMapping("/hello")
	public String helloFun(){
		return "Hello";
	}
    @PostMapping(value="/ticket-print", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> readExcelFromUpload(@RequestParam(defaultValue = "2") int designId, @RequestParam("file") MultipartFile file) {
        Map<String, Object> returnData = new HashMap<>();
        try {
            List<Map<String, Object>> dataList = new ArrayList<>();

            // Read Excel from uploaded file
            InputStream inputStream = file.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // skip header

                Map<String, Object> map = new HashMap<>();
                map.put("itemName", getCellValueAsString(row.getCell(0)));
                map.put("description", getCellValueAsString(row.getCell(1)));
                map.put("mrp", getCellValueAsDouble(row.getCell(2)));
                map.put("sellingPrice", getCellValueAsFloat(row.getCell(3)));
                map.put("savePrice", getCellValueAsFloat(row.getCell(4)));

                dataList.add(map);
            }

            workbook.close();
            inputStream.close();
 
            String design = (designId==1)?"ticket-template":"ticket-template-1"; 		
            // Generate PDF using JasperReports
            String jrxmlPath = "E:/Labels/"+design+".jrxml";
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dataList);
//            JasperReport jasperReport = JasperCompileManager.compileReport(
//                    getClass().getClassLoader().getResourceAsStream("ticket-template.jrxml")
//            );
            
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlPath);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);
            
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, baos);
            byte[] pdfBytes = baos.toByteArray();

            // Convert to Base64
            String base64Pdf = Base64.getEncoder().encodeToString(pdfBytes);
            returnData.put("pdfData", base64Pdf);
            returnData.put("status", "Success");
            returnData.put("statusCode", "200");
            returnData.put("message", "PDF Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            returnData.put("status", "Error");
            returnData.put("statusCode", "500");
            returnData.put("message", "Failed to create PDF: " + e.getMessage());
        }
        return returnData;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return ""; // empty string for null
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            default: return "";
        }
    }

    private float getCellValueAsFloat(Cell cell) {
        if (cell == null) return 0f; // default 0 for null
        switch (cell.getCellType()) {
            case NUMERIC: return (float) cell.getNumericCellValue();
            case STRING:
                try { return Float.parseFloat(cell.getStringCellValue()); }
                catch (NumberFormatException e) { return 0f; }
            default: return 0f;
        }
    }
    private double getCellValueAsDouble(Cell cell) {
        if (cell == null) return 0d; // default 0 for null
        switch (cell.getCellType()) {
            case NUMERIC: return (double) cell.getNumericCellValue();
            case STRING:
                try { return Float.parseFloat(cell.getStringCellValue()); }
                catch (NumberFormatException e) { return 0d; }
            default: return 0d;
        }
    }
    
    @PostMapping(value="/ticket-print-data", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> ticketPrint(@RequestBody TicketPrintList ticketPrintList) {
        Map<String, Object> returnData = new HashMap<>();
        try {
            List<Map<String, Object>> dataList = new ArrayList<>();

         
 
            String design = (ticketPrintList.getDesignId()==1)?"ticket-template":"ticket-template-1"; 		
            // Generate PDF using JasperReports
            String jrxmlPath = "E:/Labels/"+design+".jrxml";
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(ticketPrintList.getTicketData());
//            JasperReport jasperReport = JasperCompileManager.compileReport(
//                    getClass().getClassLoader().getResourceAsStream("ticket-template.jrxml")
//            );
            
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlPath);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);
            
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, baos);
            byte[] pdfBytes = baos.toByteArray();

            // Convert to Base64
            String base64Pdf = Base64.getEncoder().encodeToString(pdfBytes);
            returnData.put("pdfData", base64Pdf);
            returnData.put("status", "Success");
            returnData.put("statusCode", "200");
            returnData.put("message", "PDF Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            returnData.put("status", "Error");
            returnData.put("statusCode", "500");
            returnData.put("message", "Failed to create PDF: " + e.getMessage());
        }
        return returnData;
    }

}
