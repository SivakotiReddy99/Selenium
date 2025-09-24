package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



import org.apache.poi.ss.usermodel.Sheet; 

public class FetchDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// Convert Physical File To Java Object
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
        //Fetch The WorkBook
		Workbook wb=WorkbookFactory.create(fis);
		//Fetch The Sheet
		Sheet sh = wb.getSheet("data");
		//Fetch The Row
		Row r=sh.getRow(1);
		//Fetch The Cell
		Cell  c=r.getCell(1);
		Cell c1=r.getCell(0);
		//Fetch The Data
		double data = c.getNumericCellValue();
		String data1=c1.getStringCellValue();
		
		System.out.println(data);
		System.out.println(data1);
	}

}
//Fetch Multiple Data In Excell is Task