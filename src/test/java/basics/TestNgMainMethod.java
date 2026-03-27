package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNgMainMethod {
	
	@Test
	public void main()
	{
		System.out.println("Hey, Mayuri ");
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		
	}

}
