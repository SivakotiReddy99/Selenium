package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleDataInExcell {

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
		//Cell  c=r.getCell(1);
		// Step 5: Iterate through multiple rows of data
				int lastRow = sh.getLastRowNum();
				for(int i=1; i<=lastRow; i++) {				
		 
		//Fetch The Data
		//double data = c.getNumericCellValue();
				
		System.out.println(lastRow);
	}

}
}
