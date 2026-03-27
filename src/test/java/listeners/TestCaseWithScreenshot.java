package listeners;

import static org.testng.Assert.fail;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DWSLogin;

@Listeners(com.crm.listeners.TakeScreenShotWithListeners.class)
public class TestCaseWithScreenshot extends DWSLogin implements ITestListener {
	
	@Test(priority = 0)
	public void main1()
	{
		System.out.println("i am main1");	
	}
	@Test(priority = 1)
	public void main2()
	{
		
		System.out.println("i am main2");
		fail();
	}
	@Test(priority = 2, dependsOnMethods = "main2")
	public void main3()
	{
		
		System.out.println("i am main3");	
	}
	

}
