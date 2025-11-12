package Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public static FileInputStream fis;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	
	public static String readExcel(int rowC,int colC) throws IOException  {
		fis=new FileInputStream("D:\\OrangeHrm\\OrangeHRM\\src\\test\\resources\\file.xlsx");
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheetAt(0);
		return sheet.getRow(rowC).getCell(colC).getStringCellValue();
	}
	
}
