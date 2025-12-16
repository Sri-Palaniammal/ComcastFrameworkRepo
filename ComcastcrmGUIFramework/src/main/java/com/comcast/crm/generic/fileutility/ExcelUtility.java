package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromExcel(String sheetName,int row_num,int column_num) throws Exception {
		FileInputStream fis=new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data=wb.getSheet(sheetName).getRow(row_num).getCell(column_num).getStringCellValue();
		wb.close();
		return data;
	}
	
	public int getRowCount(String sheetname) throws Exception {
		FileInputStream fis=new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int count=wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		return count;
		
	}
	
	public void setDataIntoExcel(String sheetname, int rownum, int columnnum) throws Exception {
		FileInputStream fis=new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rownum).createCell(columnnum);
		
		FileOutputStream fos=new FileOutputStream("./TestData/TestScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}
}
