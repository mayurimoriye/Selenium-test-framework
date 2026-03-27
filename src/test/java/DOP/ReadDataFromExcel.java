package DOP;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadDataFromExcel {
	@Test
	public void realExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\selenium\\DWSLogin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		String email1 = sh.getRow(0).getCell(0).toString();
		System.out.println(email1);
		String pswd1 = sh.getRow(0).getCell(1).toString();
		System.out.println(pswd1);
		String email2 = sh.getRow(1).getCell(0).toString();
		System.out.println(email2);
		String pswd2 = sh.getRow(1).getCell(1).toString();
		System.out.println(pswd2);
		String email3 = sh.getRow(2).getCell(0).toString();
		System.out.println(email3);
		String pswd3 = sh.getRow(2).getCell(1).toString();
		System.out.println(pswd3);
		
	}
}