package assignment3;
//open the browser 
//maximize
//enter into dws page
//perform login 
//add 25$ gift cart which is present in the home page to shopping cart 
//check  wheather the product is successfully add in the shopping cart or not
//remove 25$ gift cart from shopping cart 
//logout 
//close

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task3{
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
		
		Thread.sleep(2000);
		WebElement symbol = driver.findElement(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		act.scrollToElement(symbol).perform();
		
		 driver.findElement(By.xpath("(//input[@value='Add to cart'])")).click();
	     Thread.sleep(1000);
	     
	     
	     driver.findElement(By.xpath("(//input[@id='giftcard_2_RecipientName'])")).sendKeys("Mayuri");
	     driver.findElement(By.xpath("(//input[@id='giftcard_2_RecipientEmail'])")).sendKeys("mayurimoriye844@gmail.com");
	    
	     driver.findElement(By.xpath("(//textarea[@id='giftcard_2_Message'])")).sendKeys("This is for you!");
	     driver.findElement(By.xpath("(//input[@value='Add to cart'])")).click();
	     driver.findElement(By.xpath("//span[@class='cart-label']")).click();
	     WebElement box = driver.findElement(By.xpath("//input[@name='removefromcart']"));
	     box.click();
	     soft.assertTrue(box.isSelected(),"it is not selected");
	     System.out.println("it is selected");
	     driver.findElement(By.xpath("//input[@name='updatecart']")).click();
	     
	     
	     driver.findElement(By.cssSelector(".ico-logout")).click();
		 driver.close();
	}

}