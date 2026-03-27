package POM;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.BaseClass.OrangeHRMLogin;
import com.crm.pom.Admin;

public class AdminModule extends OrangeHRMLogin{	
	@Test
	public void main() throws IOException, InterruptedException
	{
		preConditions();
		
		Actions act = new Actions(driver);
		Admin admin = new Admin(driver);
		SoftAssert soft = new SoftAssert();
		
		admin.adminButton().click();
		Thread.sleep(5000);
		admin.addButton().click();	
		Thread.sleep(5000);
		admin.userRole().click();
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(3000);
		admin.employeeName().sendKeys("t");
		Thread.sleep(15000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(3000);
		admin.status().click();	
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(3000);
		String username = "aakash123";
		admin.usernameField().sendKeys(username);
		Thread.sleep(5000);
		admin.passwordField().sendKeys("mayuri@123");
		admin.confirmPasswordField().sendKeys("mayuri@123");
		admin.saveButton().click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[2]")).sendKeys("aakash123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(8000);
		
		String record = driver.findElement(By.xpath("//div[text()='"+username+"']")).getText();
		soft.assertEquals(record,"aakash12","user not found");
		System.out.println("user found");
		
		
//		driver.findElement(By.cssSelector(".oxd-userdropdown-name")).click();
//		driver.findElement(By.xpath("(//a[contains(@role,'menuitem')])[4]")).click();
//		Thread.sleep(5000);
		
		//driver.quit();
		
	}
	
	
	
}
