package assignment1;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class GiftCartDWS extends DWSBaseclass {
	
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(2000);
		
		login();
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.className("picture")).click();
		driver.findElement(By.className("recipient-name")).sendKeys("sanika bansode");
		driver.findElement(By.className("recipient-email")).sendKeys("sanikabansode@gmail.com");
		//driver.findElement(By.className("sender-name")).sendKeys("mayuri moriye");
		//driver.findElement(By.className("sender-email")).sendKeys("mayurimoriye@gmail.com");
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		WebElement quantity = driver.findElement(By.className("qty-input"));
		quantity.clear();
		quantity.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		act.keyUp(Keys.PAGE_UP).perform();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Shopping cart")).click();
		
		logOut();
		
		Thread.sleep(1000);
		
		postCondition();
		
		
	}

}
