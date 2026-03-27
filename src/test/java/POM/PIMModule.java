package POM;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRMLogin;
import com.crm.pom.PIM;

public class PIMModule extends OrangeHRMLogin{

	@Test
	public void main() throws IOException, InterruptedException
	{
		preConditions();
		
		PIM pim = new PIM(driver);
		Actions act = new Actions(driver);
		
		pim.pimButton().click();
		pim.employeeList().click();
		pim.employeeName().sendKeys("mayu");
		Thread.sleep(5000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		pim.searchButton().click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector(".oxd-userdropdown-name")).click();
		driver.findElement(By.xpath("(//a[contains(@role,'menuitem')])[4]")).click();
		Thread.sleep(5000);
		
		driver.quit();
		
		
		
		
	}
}
