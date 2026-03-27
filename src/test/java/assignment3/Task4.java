package assignment3;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

//open the browser 
//maximixe
//enter into dws page
//perform login 
//click all the e commerce link which is present in the footer section one by one click except rss
//verify wheather all the links has be open in different page 
//logout 
//close
public class Task4 {
	
	@Test
	public void main() throws InterruptedException
	{
		SoftAssert soft  = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		
		//perform login 
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys("Mayuri@123");
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		
		
		WebElement google = driver.findElement(By.className("google-plus"));
		act.scrollToElement(google).perform();
		//String parent = driver.getWindowHandle();
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//li//a"));

		for(WebElement web : links)
	    {
			act.keyDown(Keys.CONTROL).click(web).perform();
	    	Thread.sleep(1000);
	    	if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/news/rss/1")) 
	    	{	
	    	driver.navigate().back();
	    	}
	    	 soft.assertTrue(web.isSelected(),"it is not selected");
	    }
		
		
		driver.findElement(By.className("ico-logout")).click();
		driver.close();

	}
	

}
