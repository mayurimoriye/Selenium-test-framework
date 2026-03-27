package assignment3;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

//open the browser 
//maximixe
//enter into dws page
//perform login 
//click excellent, good, poor, very bad button 
//check wheather all the radio buttons is clickable 
//logout 
//close
public class Task1 {
	
	@Test
	public void main() throws InterruptedException
	{
		SoftAssert soft  = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//perform login 
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("mayurimoriye844@gmail.com");
		driver.findElement(By.xpath("//input[@class='password']")).sendKeys("Mayuri@123");
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		List<WebElement> poll = driver.findElements(By.name("pollanswers-1"));
		
		 for(WebElement web : poll )
		 {
		     web.click();
		     Thread.sleep(1000);
		     soft.assertTrue(web.isSelected(),"it is not selected");
		     System.out.println("it is selected");
		 }
		
		driver.findElement(By.className("ico-logout")).click();
		driver.close();

	}
	
	

}
