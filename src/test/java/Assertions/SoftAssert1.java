package Assertions;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1{
public static WebDriver driver = null;
	
	@Test
	public void main() throws InterruptedException
	{
		
		SoftAssert soft = new SoftAssert();
		soft.assertNull(driver,"not contain null");
		System.out.println("it is contain null");
		
		String expected_url = "https://demowebshop.tricentis.com/";		
		driver= new ChromeDriver();
		
		soft.assertNotNull(driver,"contain null");
		System.out.println("not contain null");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_url = driver.getCurrentUrl();
		soft.assertEquals(actual_url,expected_url);
		//assertNotEquals(actual_url,expected_url);
		 System.out.println("i am in DWS");
		
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		//excellent.click();
		
		//assertTrue(excellent.isSelected(),"execellent button is not click");
		soft.assertFalse(excellent.isSelected(),"excellent button is selected");
		System.out.println("excellent button is not seleted");
		
		soft.assertAll();
	}
}
