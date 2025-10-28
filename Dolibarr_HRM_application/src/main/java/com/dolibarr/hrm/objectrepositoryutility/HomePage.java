package com.dolibarr.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage( WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="topmenu-login-dropdown")
	private WebElement clickonProfile;
	
	@FindBy(xpath = "//span[.='Logout']")
	private WebElement clickonsignout;
	
	@FindBy(id="mainmenua_hrm")
	private WebElement hrmButton;
	
	@FindBy(xpath = "//a[text()='My Dashboard']")
	private WebElement myDashboardlink;
	
	

	public WebElement getMyDashboardlink() {
		return myDashboardlink;
	}

	public WebElement getHrmButton() {
		return hrmButton;
	}

	public WebElement getClickonProfile() {
		return clickonProfile;
	}

	public WebElement getClickonsignout() {
		return clickonsignout;
	}
	
	WebDriverUtility wlib = new WebDriverUtility();
	public void logout() {
		wlib.waitforElementTobeLoaded(driver,clickonProfile );
		clickonProfile.click();
		clickonsignout.click();
	}


}
