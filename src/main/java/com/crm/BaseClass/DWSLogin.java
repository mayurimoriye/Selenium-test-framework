package com.crm.BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DWSLogin {
	
	public static WebDriver driver = null;

	@BeforeClass
	public static void preCondition() throws InterruptedException
	{
		String browser = "chrome";
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	@BeforeMethod
	public static void  login() throws InterruptedException
	{
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mayuri@123");
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
	}
	@AfterMethod
	public static void logOut()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	public static void postCondition()
	{
		driver.quit();
	}

}
