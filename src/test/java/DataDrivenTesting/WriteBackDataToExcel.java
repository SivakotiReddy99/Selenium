package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackDataToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// Convert Physical File To java Object
		FileInputStream fis= new FileInputStream("C:\\Users\\SIVAKOTIREDDY\\OneDrive\\Desktop\\TestData.xlsx");
		//Fetch The WorkBook
		Workbook wb=WorkbookFactory.create(fis);
		
		//Fetch The Sheet
		Sheet sh=wb.getSheet("data");
		//Fetch The Row
		//Row r=sh.getRow(1);
		Row r = sh.createRow(7);
		//Fetch The Cell
		Cell c = r.createCell(3);
		c.setCellValue("Selenium");
		FileOutputStream fos=new FileOutputStream("C:\\Users\\SIVAKOTIREDDY\\OneDrive\\Desktop\\TestData.xlsx");
				wb.write(fos);
		wb.close();
		
	  
	} 

}
