package assignment3;
//open the browser 
//maximixe
//enter into dws page
//perform login 
//click on the gift cart product page 
//all the gift cart  add to the shopping cart 
//check wheather all the gift cart is added successfully in shoping cart or not 
//remove all the product 
//logout 
//close

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task5 {
	
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys("Mayuri@123");
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		for(int i=0;i<14;i++)
		{
		act.keyDown(Keys.TAB).perform();
		}
		Thread.sleep(2000);
		act.keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("(//input[contains(@value,'Add to cart')])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("recipient-name")).sendKeys("sanika bansode");
		driver.findElement(By.className("recipient-email")).sendKeys("sanikabansode@gmail.com");
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
//		WebElement quantity = driver.findElement(By.className("qty-input"));
//		quantity.clear();
//		quantity.sendKeys("2");
		
		driver.findElement(By.id("add-to-cart-button-1")).click();
		
	    driver.navigate().back();
	     
	    Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[contains(@value,'Add to cart')])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("sanika bansode");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("sanikabansode@gmail.com");
		
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
//		WebElement quantity1 = driver.findElement(By.className("qty-input"));
//		quantity1.clear();
//		quantity1.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
	     driver.navigate().back();
	     Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[contains(@value,'Add to cart')])[3]")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("giftcard_3_RecipientName")).sendKeys("sanika bansode");
			Thread.sleep(2000);
//			WebElement quantity2 = driver.findElement(By.className("qty-input"));
//			quantity2.clear();
//			quantity2.sendKeys("2");
			act.keyDown(Keys.PAGE_DOWN).perform();
			 Thread.sleep(2000);
			driver.findElement(By.id("add-to-cart-button-3")).click();
		     driver.navigate().back();
		     Thread.sleep(2000);    
		driver.findElement(By.xpath("(//input[contains(@value,'Add to cart')])[4]")).click();
		Thread.sleep(2000);

		     driver.findElement(By.id("giftcard_4_RecipientName")).sendKeys("sanika bansode");
				act.keyDown(Keys.PAGE_DOWN).perform();
				Thread.sleep(2000);
//				WebElement quantity3 = driver.findElement(By.className("qty-input"));
//				quantity3.clear();
//				quantity3.sendKeys("2");
				driver.findElement(By.id("add-to-cart-button-4")).click();
			    

				act.keyUp(Keys.PAGE_UP).perform();
				Thread.sleep(2000);
				driver.findElement(By.linkText("Shopping cart")).click();
				
				
				
			WebElement box1 = driver.findElement(By.xpath("(//input[@name='removefromcart'])[1]"));
			box1.click();
			 soft.assertTrue(box1.isSelected(),"it is not selected");
			 System.out.println("it is selected");
		
			 WebElement box2 = driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]"));
				box2.click();
				 soft.assertTrue(box2.isSelected(),"it is not selected");
				 System.out.println("it is selected");
			 
				 WebElement box3 = driver.findElement(By.xpath("(//input[@name='removefromcart'])[3]"));
					box3.click();
					 soft.assertTrue(box3.isSelected(),"it is not selected");
					 System.out.println("it is selected");
					 
					 WebElement box4 = driver.findElement(By.xpath("(//input[@name='removefromcart'])[4]"));
						box4.click();
						 soft.assertTrue(box4.isSelected(),"it is not selected");
						 System.out.println("it is selected");
						 act.keyDown(Keys.PAGE_DOWN).perform();
						 driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			     
			     
			     driver.findElement(By.cssSelector(".ico-logout")).click();
				 driver.close();

		
		
		
	}

}
