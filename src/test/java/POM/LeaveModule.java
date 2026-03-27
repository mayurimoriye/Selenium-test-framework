package POM;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRMLogin;
import com.crm.pom.Leave;

public class LeaveModule extends OrangeHRMLogin {
	
	@Test
	public void main() throws IOException, InterruptedException
	{
		preConditions();
		
		Leave leave = new Leave(driver);
		Actions act = new Actions(driver);
		
		leave.leaveButton().click();
		leave.assignLeave().click();
		leave.employeeName().sendKeys("ma");
		Thread.sleep(4000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		leave.leaveType().click();
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		leave.fromDate().sendKeys("2026-16-03");
		leave.duration().click();
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		leave.assignButton().click();
		Thread.sleep(3000);
		leave.okButton().click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector(".oxd-userdropdown-name")).click();
		driver.findElement(By.xpath("(//a[contains(@role,'menuitem')])[4]")).click();
		Thread.sleep(5000);
		
		driver.quit();
	}

}
