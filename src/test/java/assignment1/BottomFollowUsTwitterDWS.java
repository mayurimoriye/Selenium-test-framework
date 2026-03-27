package assignment1;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class BottomFollowUsTwitterDWS extends DWSBaseclass{
	
public static void main(String[] args) throws InterruptedException {
	
	preCondition();
	Thread.sleep(2000);
	
	login();
	Thread.sleep(2000);
	
	String expected_url = "https://x.com/nopCommerce";
	Actions act = new Actions(driver);
	Thread.sleep(2000);
	WebElement google = driver.findElement(By.className("google-plus"));
	act.scrollToElement(google).perform();
	//String parent = driver.getWindowHandle();
	List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//li//a"));

	for(WebElement web : links)
    {
    	web.click();
    	Thread.sleep(1000);
    	if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/news/rss/1")) 
    	{	
    	driver.navigate().back();
    	}		
    }
	Set<String> allHandles = driver.getWindowHandles();
	for(String str : allHandles)
	{
		//System.out.println(str);
		driver.switchTo().window(str);
		String actual_url = driver.getCurrentUrl();
		if(actual_url.equals(expected_url))
		{
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//span[contains(text(),'Create account')]")).click();
			Thread.sleep(5000);
			
			driver.findElement(By.name("name")).sendKeys("mayuri moriye");
			driver.findElement(By.name("email")).sendKeys("mayurimoriye@gmail.com");
			driver.findElement(By.id("SELECTOR_1")).click();
			act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
			driver.findElement(By.id("SELECTOR_2")).click();
			act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
			driver.findElement(By.id("SELECTOR_3")).click();
			act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
			driver.findElement(By.xpath("//span[contains(text(),'Next')]")).click();
			Thread.sleep(2000);
			
		}
		
	}
	logOut();
	Thread.sleep(1000);
	postCondition();
	
	
	
}
}

