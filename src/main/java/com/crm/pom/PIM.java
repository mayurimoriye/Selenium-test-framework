package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIM {
	
	@FindBy(xpath = "(//a[contains(@class,'oxd-main-menu-item')])[2]")
	private WebElement pimButton;
	@FindBy(css = "a[class='oxd-topbar-body-nav-tab-item']")
	private WebElement employeeList;
	@FindBy(xpath = "(//input[contains(@placeholder,'Type for hints...')])[1]")
	private WebElement employeeName;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement searchButton;
	
	
	
	public PIM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public WebElement pimButton()
	{
		return  pimButton;
	}
	public WebElement employeeList()
	{
		return employeeList;
	}
	public WebElement employeeName()
	{
		return employeeName;
	}
	public WebElement searchButton()
	{
		return searchButton;
	}
	

}
