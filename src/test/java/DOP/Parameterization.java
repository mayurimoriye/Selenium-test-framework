package DOP;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Parameterization {
	
	public static WebDriver driver;
	//String browser = "Chrome";
	@Parameters({"browser","url","email","password"})
	@Test
	public void main(String browser, String url, String email, String password)
	{
		if(browser.equalsIgnoreCase(browser))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase(browser))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase(browser))
		{
			driver = new FirefoxDriver();
		}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys(email);
	driver.findElement(By.id("Password")).sendKeys("password");
	driver.findElement(By.id("RememberMe")).click();
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}

}
