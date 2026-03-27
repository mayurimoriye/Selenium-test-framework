package TestNGFeatures;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.DWSLogin;

public class TestCase1 extends DWSLogin {
	
	@Test
	public  void tc_001()
	{
		System.out.println("tc_001");
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}
	@Test
	public void tc_002()
	{
		System.out.println("tc_002");
	}
	public void tc_003()
	{
		System.out.println("tc_003");
	}

}
