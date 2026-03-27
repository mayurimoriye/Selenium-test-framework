package basics;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TimeOut {
		
		@Test(timeOut=2000)
		public void createAccount() throws InterruptedException
		{
			WebDriver driver  = new ChromeDriver();
			driver.manage().window().maximize();
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.chennaisuperkings.com/");
			Thread.sleep(2000);
			driver.close();
			//fail("Account is not created");
			
		}
		@Test(dependsOnMethods = "createAccount")
		public void updateAccount()
		{
			WebDriver driver  = new ChromeDriver();;
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.iplt20.com/teams/mumbai-indians");
			driver.close();
			
		}
		@Test()
		public void deleteAccount()
		{
			WebDriver driver  = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.royalchallengers.com/");
			driver.close();
			
		}

}

                                                     