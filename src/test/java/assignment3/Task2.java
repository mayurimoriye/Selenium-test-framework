package assignment3;


import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
//open the browser 
//maximixe
//enter into dws page
//perform login 
//click on digital download page 
//add all the products to the shoping cart 
//after adding all the products remove only the product which is having highest price 
//verify the wheather the product is successfully removed in shopiing cart
//logout 
//close
import org.testng.asserts.SoftAssert;

public class Task2 {
	
	@Test
	public void main() throws InterruptedException
	{
		
		SoftAssert soft  = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Actions act = new Actions(driver);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//perform login 
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys("Mayuri@123");
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Digital downloads")).click();
		   
	 
		
		
	    List<WebElement> addToCart = driver.findElements(By.xpath("//input[contains(@value,'Add to cart')]"));
	    
	    for (WebElement web : addToCart) {
	    	 web.click();  
	        Thread.sleep(1000);
	    }
	    
	    
	    driver.findElement(By.xpath(""));

//	    for (int i = 0; i < 3; i++) {
//
//	        List<WebElement> add = driver.findElements(By.xpath("//input[@value='Add to cart']"));
//	        List<WebElement> prices = driver.findElements(By.cssSelector(".add-info>div>span"));
//	        Thread.sleep(2000);
//	        add.get(i).click();
//	        System.out.println(prices.get(i).getText());
//	        Thread.sleep(1000);
//	    }
	    
		act.keyUp(Keys.PAGE_UP).perform();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Shopping cart")).click();
		
	   
	    
	}

}
