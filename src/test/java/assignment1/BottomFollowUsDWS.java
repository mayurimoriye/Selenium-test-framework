package assignment1;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class BottomFollowUsDWS extends DWSBaseclass {
	
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(2000);
		
		login();
		Thread.sleep(2000);
		
		String expected_url = "https://www.facebook.com/nopCommerce";
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		WebElement google = driver.findElement(By.className("google-plus"));
		act.scrollToElement(google).perform();
		String parent = driver.getWindowHandle();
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
				
				driver.findElement(By.xpath("//span[contains(text(),'Create new account')]")).click();
				Thread.sleep(2000);
				
				driver.findElement(By.id("_R_1cl2p4jikacppb6amH1_")).sendKeys("mayuri");
				driver.findElement(By.id("_R_1kl2p4jikacppb6amH1_")).sendKeys("moriye");
				driver.findElement(By.id("_r_3_")).click();
				act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
				driver.findElement(By.id("_r_9_")).click();
				act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
				driver.findElement(By.id("_r_f_")).click();
				act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
				driver.findElement(By.id("_R_mad6p4jikacppb6amH2_")).click();
				act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
				
				driver.findElement(By.id("_R_6ad8p4jikacppb6amH1_")).sendKeys("7589896636");
				driver.findElement(By.id("_R_clap4jikacppb6amH1_")).sendKeys("mayuri@133487945");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//span[contains(text(),'Submit')]")).click();
				
			}
			
		}
		logOut();
		Thread.sleep(1000);
		postCondition();
		
		
		
	}
	

}
