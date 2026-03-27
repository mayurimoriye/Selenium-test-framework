package DOP;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAndDDT {
	
	public class DifferentData1 {
		
//		@DataProvider(name="dwsLogin")
//		public Object[][] sender() throws EncryptedDocumentException, IOException
//		{
//			Object[][] obj = new Object[3][2];
//			FileInputStream fis = new FileInputStream("C:\\\\selenium\\\\DWSLogin.xlsx");
//			Workbook wb = WorkbookFactory.create(fis);
//			Sheet sh = wb.getSheet("Sheet1");
//			obj[0][0] = sh.getRow(0).getCell(0).toString();
//			obj[0][1] = sh.getRow(0).getCell(1).toString();
//			obj[1][0] = sh.getRow(1).getCell(0).toString();
//			obj[1][1] = sh.getRow(1).getCell(1).toString();
//			obj[2][0] = sh.getRow(2).getCell(0).toString();
//			obj[2][1] = sh.getRow(2).getCell(1).toString();
//
//			return obj;
//		}
		
		// updated 
		@DataProvider(name="dwsLogin")
		public Object[][] sender() throws EncryptedDocumentException, IOException
		{
			
			FileInputStream fis = new FileInputStream("C:\\\\selenium\\\\DWSLogin.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh = wb.getSheet("Sheet1");
			int row = sh.getPhysicalNumberOfRows();
			int column = sh.getRow(0).getPhysicalNumberOfCells();
			System.out.println(row+"==="+column);
			Object obj[][] = new Object[row][column];
			
			for(int i=0; i<row; i++)
			{
				for( int j = 0; j<column; j++)
				{
					obj[i][j]=sh.getRow(i).getCell(j);
				}
			}

			return obj;
		}

		
		@Test(dataProvider = "dwsLogin")
		public void reciever(String username, String password )
		{
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys(username);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.id("RememberMe")).click();
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
		}
	}
}

