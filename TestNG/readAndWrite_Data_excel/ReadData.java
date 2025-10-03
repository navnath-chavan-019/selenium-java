package readAndWrite_Data_excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadData {
	
	@Test
	public void readData() throws IOException {
		
		FileInputStream fis=new FileInputStream("D:\\Doc\\read data.xlsx");
		
		@SuppressWarnings("resource")
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		
		XSSFSheet sheet=wb.getSheetAt(0);
		
		String data1=sheet.getRow(0).getCell(0).getStringCellValue();
		
		String data2=sheet.getRow(1).getCell(0).getStringCellValue();
		
		System.out.println(data1);
		System.out.println(data2);
	}

}
