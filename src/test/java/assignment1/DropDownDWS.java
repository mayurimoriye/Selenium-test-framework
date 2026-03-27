package assignment1;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownDWS extends DWSBaseclass {
	
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(2000);
		
		login();
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		Thread.sleep(1000);
		

		WebElement click1 = driver.findElement(By.id("products-pagesize"));
		
		Select sel = new Select(click1);
		int i = 0;
		List<WebElement> options =sel.getOptions();
		for(WebElement web : options)
		{
			click1 = driver.findElement(By.id("products-pagesize"));
			sel = new Select(click1);
			String text = options.get(i).getText();
			System.out.println(text);
			sel.selectByIndex(i++);
			Thread.sleep(500);
		}
		Thread.sleep(2000);
		WebElement click2 = driver.findElement(By.id("products-orderby"));
		
		Select sel2 = new Select(click2);
		int j = 0;
		List<WebElement> option =sel2.getOptions();
		for(WebElement web : option)
		{
			click2 = driver.findElement(By.id("products-orderby"));
			sel2 = new Select(click2);
			String text = option.get(i).getText();
			System.out.println(text);
			sel2.selectByIndex(j++);
			Thread.sleep(500);
		}
		
		WebElement click3 = driver.findElement(By.id("products-viewmode"));
		
		Select sel3 = new Select(click3);
		int k = 0;
		List<WebElement> opt =sel3.getOptions();
		for(WebElement web : opt)
		{
			click3 = driver.findElement(By.id("products-viewmode"));
			sel3 = new Select(click3);
			String text = opt.get(i).getText();
			System.out.println(text);
			sel3.selectByIndex(k++);
			Thread.sleep(500);
		}
    	
		logOut();
		
		postCondition();
		
				
				
	}

}
