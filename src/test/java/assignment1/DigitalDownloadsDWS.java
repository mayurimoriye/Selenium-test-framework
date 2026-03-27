package assignment1;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DigitalDownloadsDWS extends DWSBaseclass {
	
public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(2000);
		
		login();
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
		String parent = driver.getWindowHandle();

		WebElement digitalDownloads = driver.findElement(By.linkText("Digital downloads"));
		act.keyDown(Keys.SHIFT).click(digitalDownloads).keyUp(Keys.SHIFT).perform();
		Thread.sleep(2000);

		Set<String> handles = driver.getWindowHandles();
		for(String handle : handles)
		{
		    if(!handle.equals(parent))
		    {
		        driver.switchTo().window(handle);
		        break;
		    }
		}

		List<WebElement> addToCarts = driver.findElements(By.xpath("//input[contains(@value,'Add to cart')]"));
	    for(WebElement web : addToCarts)
		  	{
	    		web.click();
		    	Thread.sleep(1000);
		    	
		    }

		//logOut();
		
		//Thread.sleep(1000);
		
		//postCondition();
		
		
	}

}
