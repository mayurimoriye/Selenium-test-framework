package com.crm.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OrangeHRMLogin {
	public static WebDriver driver = null;
	
	public static void  preConditions() throws IOException 
	{
		 Properties prop = new Properties();
		 FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\configuration.properties");
		 prop.load(fis);
		 String browser = prop.getProperty("browser");
		 String url = prop.getProperty("url");
		 String username = prop.getProperty("username");
		 String password = prop.getProperty("password");
		 
			 	if (browser.equals("chrome")) 
			 	{
					driver= new ChromeDriver();
				}
				else if (browser.equals("edge")) 
				{
					driver= new EdgeDriver();
				}
				else if (browser.equals("firefox")) 
				{
					driver= new FirefoxDriver();
				}
				else 
				{
					driver = new ChromeDriver();
				}
			 
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get(url);	
	        driver.findElement(By.name("username")).sendKeys(username);
		    driver.findElement(By.name("password")).sendKeys(password);
		    driver.findElement(By.xpath("//button[@type='submit']")).click();	
	}

	
	   
	    
}