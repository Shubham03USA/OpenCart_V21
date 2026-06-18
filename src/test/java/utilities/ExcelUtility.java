package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility 
{
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook wb;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public XSSFCellStyle style;
	String path;
	
	public ExcelUtility(String path)
	{
		this .path = path;
	}
	
	public int getRowCount(String SheetName) throws Throwable
	{
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(SheetName);
		int rowcount = sheet.getLastRowNum();
		wb.close();
		fi.close();
		return rowcount;
	}
	
	//Cell Count
	public int getCellCount(String SheetName, int rownum) throws Throwable 
	{
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(SheetName);
		row = sheet.getRow(rownum);
		int cellcount = row.getLastCellNum();
		wb.close();
		fi.close();
		return cellcount;
	}
	
	// getting particular cell data
	public String getCellData(String SheetName, int rownum, int colnum) throws Throwable {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sheet = wb.getSheet(SheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);

		String data;
		try {
			// data = cell.toString();
			DataFormatter formatter = new DataFormatter();
			data = formatter.formatCellValue(cell); // return the format value of a cell as a string
		} catch (Exception e) {
			data = "";
		}

		wb.close();
		fi.close();
		return data;
	}
	
	// set cell data

	public void setCellData(String SheetName, int rownum, int colnum, String data) throws Throwable {
		File xlfile = new File(path);
		if (!xlfile.exists()) 
		{
			wb = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			wb.write(fo);
		}
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);

		if (wb.getSheetIndex(SheetName) == -1)
			wb.createSheet(SheetName);
		sheet = wb.getSheet(SheetName);

		if (sheet.getRow(rownum) == null)
			sheet.createRow(rownum);
		    row = sheet.getRow(rownum);
		    
		cell = row.getCell(colnum);
		cell.setCellValue(data);

		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}
	
	//filling  Green color
			public void fillGreenColor(String SheetName, int rownum, int colnum) throws Throwable
			{
				fi = new FileInputStream(path);
				wb = new XSSFWorkbook(fi);
				sheet = wb.getSheet(SheetName);
				
				row = sheet.getRow(rownum);				
				cell = row.getCell(colnum);
				
				//Filling Color in cell Background
				style = wb.createCellStyle();
				
				style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
				style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				
				cell.setCellStyle(style);
				wb.write(fo);
				
				wb.close();
				fi.close();
				fo.close();
			}
			
			//filling Red color
			public void fillRedColor(String SheetName, int rownum, int colnum) throws Throwable
			{
			
				fi = new FileInputStream(path);
				wb = new XSSFWorkbook(fi);
				sheet = wb.getSheet(SheetName);
				
				row = sheet.getRow(rownum);				
				cell = row.getCell(colnum);
				
				//Filling Color in cell Background
				style = wb.createCellStyle();
				
				style.setFillForegroundColor(IndexedColors.RED.getIndex());
				style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				
				cell.setCellStyle(style);
				wb.write(fo);
				
				wb.close();
				fi.close();
				fo.close();
			}	
}
