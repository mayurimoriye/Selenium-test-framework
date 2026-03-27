package assignment1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DWSBaseclass {
	
public static WebDriver driver = null;
	
	public static void preCondition() throws InterruptedException
	{
		String expected_url = "https://demowebshop.tricentis.com/";
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		String actual_url = driver.getCurrentUrl();
		if(expected_url.equals(actual_url))
		{
			System.out.println("pass");
		}
		Thread.sleep(2000);	
	}
	public static void  login() throws InterruptedException
	{
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mayuri@123");
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
	}
	public static void logOut()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	public static void postCondition()
	{
		driver.quit();
	}


}
