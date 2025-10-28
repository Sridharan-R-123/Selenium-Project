package com.dolibarr.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.fileutility.FileUtility;

public class LoginPage {
	
	FileUtility flib = new FileUtility();
	
	WebDriver driver;
	
	public LoginPage ( WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(id = "username")
	private WebElement usernametxtfield;

	@FindBy(id = "password")
	private WebElement passtxtfield;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement loginbutton;

	public WebElement getUsernametxtfield() {
		return usernametxtfield;
	}

	public WebElement getPasstxtfield() {
		return passtxtfield;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
	@FindBy(xpath = "//div[@class='jnotify-message']")
	private WebElement invalidMessage;
	
	
	
	

	public WebElement getInvalidMessage() {
		return invalidMessage;
	}

	public void setInvalidMessage(WebElement invalidMessage) {
		this.invalidMessage = invalidMessage;
	}

	public void logintoAdmin(String username, String pass) throws Throwable {
		
		
		usernametxtfield.sendKeys(username);
		passtxtfield.sendKeys(pass);
		loginbutton.click();
	}

	

	public void logintoEmployee(String username, String pass) {

		usernametxtfield.sendKeys(username);
		passtxtfield.sendKeys(pass);
		loginbutton.click();

	}

	
}
