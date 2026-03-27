package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	
	@FindBy(xpath = "(//a[contains(@class,'oxd-main-menu-item')])[3]")
	private WebElement leaveButton;
	@FindBy(xpath = "(//a[contains(@class,'oxd-topbar-body-nav-tab-item')])[4]")
	private WebElement assignLeave;
	@FindBy(xpath = "//input[contains(@placeholder,'Type for hints...')]")
	private WebElement employeeName;
	@FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[1]")
	private WebElement leaveType;
	@FindBy(xpath = "(//input[contains(@placeholder,'yyyy-dd-mm')])[1]")
	private WebElement fromDate;
	@FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[1]")
	private WebElement duration;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement assignButton;
	@FindBy(xpath = "(//button[@type='button'])[5]")
	private WebElement okButton;
	
	public Leave(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement leaveButton()
	{
		return leaveButton;
	}
	public WebElement assignLeave()
	{
		return assignLeave;
	}
	public WebElement employeeName()
	{
		return employeeName;
	}
	public WebElement leaveType()
	{
		return leaveType;
	}
	public WebElement fromDate()
	{
		return fromDate;
	}
	public WebElement duration()
	{
		return duration;
	}
	public WebElement assignButton()
	{
		return assignButton;
	}
	public WebElement okButton()
	{
		return okButton;
	}
	
}
