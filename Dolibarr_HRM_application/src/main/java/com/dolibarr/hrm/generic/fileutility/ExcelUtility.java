package com.dolibarr.hrm.generic.fileutility;

import java.io.FileInputStream;


import java.io.FileOutputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * @author Sridharan R
 * This class consist of method related to excel file
 */
public class ExcelUtility {
	
	/**
	 * This method use to read the data from the excel file provided sheetname, row
	 * and cell.
	 * 
	 * @param SheetName
	 * @param rowNum
	 * @param celNum
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromExcelFile(String  sheetname, int rownum , int cellnum) throws Throwable, IOException {
		
		FileInputStream fis = new FileInputStream("./testdata/dolibarrtestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 String data = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		 wb.close();
		return data;	
	}

	/**
	 * This method use to get the rowcount from the excel file provided sheetname.
	 * 
	 * @param SheetName
	 * @return
	 * @throws Throwable
	 */
	
	public void getDataBacktoExcel(String sheetname , int rownum, int cellnum, String data) throws Throwable {
		FileInputStream fis =new FileInputStream("./testdata/dolibarrtestdata.xlsx");
		Workbook wb =  WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		Row row = sh.getRow(rownum);
		Cell cel = row.createCell(cellnum);
		cel.setCellType(CellType.STRING);
		cel.setCellValue(data);
		FileOutputStream fos = new FileOutputStream("./testdata/dolibarrtestdata.xlxs");
		wb.write(fos);
		wb.close();
		
	}
	
	
}
