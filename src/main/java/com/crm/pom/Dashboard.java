package com.crm.pom;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Dashboard{	
	
	@FindBy(css="p[class='oxd-userdropdown-name']")
	private WebElement profile;
	@FindBy(xpath ="(//a[contains(@role,'menuitem')])[3]")
	private WebElement changePassword;
	@FindBy(xpath ="(//input[contains(@type,'password')])[1]")
	private WebElement currentPassword;
	@FindBy(xpath ="(//input[contains(@type,'password')])[2]")
	private WebElement passworField;
	@FindBy(xpath ="(//input[contains(@type,'password')])[3]")
	private WebElement confirmPasswordField;
	@FindBy(css ="button[type='submit']")
	private  WebElement saveButton;
	
	
	
	public WebElement profile()
	{
		return profile;
	}
	public WebElement changePassword()
	{
		return changePassword;
	}
	public WebElement currentPassword()
	{
		return currentPassword;
	}
	public WebElement passworField()
	{
		return passworField;
	}
	public WebElement confirmPasswordField()
	{
		return confirmPasswordField;
		
	}
	public WebElement saveButton()
	{
		return saveButton;
		
	}
	public Dashboard(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	

	
}
