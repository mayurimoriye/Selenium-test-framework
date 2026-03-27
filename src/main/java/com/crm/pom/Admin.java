package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
	
	@FindBy(xpath = "(//a[contains(@class,'oxd-main-menu-item')])[1]")
	private WebElement adminButton;
	@FindBy(css=".oxd-icon.bi-plus.oxd-button-icon")
	private WebElement addButton;
	@FindBy(xpath="(//div[contains(@class,'oxd-select-wrapper')])[1]")
	private WebElement userRole;
	@FindBy(xpath="//input[contains(@placeholder,'Type for hints...')]")
	private WebElement employeeName;
	@FindBy(xpath="(//div[contains(@class,'oxd-select-text-input')])[2]")
	private WebElement status;
	@FindBy(xpath="(//input[contains(@autocomplete,'off')])[1]")
	private WebElement usernameField;
	@FindBy(xpath="(//input[contains(@autocomplete,'off')])[2]")
	private WebElement passwordField;
	@FindBy(xpath="(//input[contains(@autocomplete,'off')])[3]")
	private WebElement confirmPasswordField;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement saveButton;

	public Admin(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement adminButton()
	{
		return adminButton;	
	}
	public WebElement addButton()
	{
		return addButton;	
	}
	public WebElement userRole()
	{
		return userRole;	
	}
	public WebElement employeeName()
	{
		return employeeName;
	}
	public WebElement status()
	{
		return status;
	}
	public WebElement usernameField()
	{
		return usernameField;
	}
	public WebElement passwordField()
	{
		return passwordField;
	}
	public WebElement confirmPasswordField()
	{
		return confirmPasswordField;
	}
	public WebElement saveButton()
	{
		return saveButton;
	}

}
