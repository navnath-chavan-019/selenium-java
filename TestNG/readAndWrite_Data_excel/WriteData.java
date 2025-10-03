package readAndWrite_Data_excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WriteData {
	
	@Test
	public void writeData() throws IOException {
		FileInputStream fis=new FileInputStream("D:\\Doc\\writeData.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheetAt(0);
		
		sheet.createRow(1).createCell(0).setCellValue("Selenium");
		sheet.createRow(2).createCell(1).setCellValue("Java");
		
		FileOutputStream fos=new FileOutputStream("D:\\Doc\\writeData.xlsx");
		wb.write(fos);
		wb.close();
	}

}
