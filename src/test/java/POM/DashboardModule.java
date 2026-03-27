package POM;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRMLogin;
import com.crm.pom.Dashboard;

public class DashboardModule extends OrangeHRMLogin {
	
	@Test
	public void main() throws IOException, InterruptedException
	{
		preConditions();
		
		Dashboard dash = new Dashboard(driver);
		dash.profile().click();
		dash.changePassword().click();
		dash.currentPassword().sendKeys("admin123");
		dash.passworField().sendKeys("mayuri123");
		dash.confirmPasswordField().sendKeys("mayuri123");
		dash.saveButton().click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector(".oxd-userdropdown-name")).click();
		driver.findElement(By.xpath("(//a[contains(@role,'menuitem')])[4]")).click();
		Thread.sleep(5000);
		
		driver.quit();
	}
	
}
