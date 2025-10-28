package com.dolibarr.hrm.objectrepositoryutility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.webdriverutility.JavaUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class NewLeavePage {
	
	WebDriver driver ;
	
	public NewLeavePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[@id='select2-type-container']")
	private WebElement leavedropdown;
	
	@FindBy(xpath ="//li[@class='select2-results__option' and .='Sick leave']")
	private WebElement sickleavetypeoptions;
	
	@FindBy(xpath ="//li[@class='select2-results__option' and .='Other leave']")
	private WebElement otherleavetypeoptions;
	
	@FindBy(xpath ="//li[@class='select2-results__option select2-results__option--highlighted' and .='Paid vacation (Notice period: 7 days)']")
	private WebElement paidleavetypeoptions;
	
	
	@FindBy (id =  "date_debut_")
	private WebElement startdate;
	
	@FindBy(xpath ="//button[@id='date_debut_ButtonNow']")
	private WebElement startdatebutton;
	
	public WebElement getStartdatebutton() {
		return startdatebutton;
	}
	
	
	@FindBy(id = "date_fin_")
	private WebElement enddatebutton;
	
	@FindBy(id = "date_fin_day")
	private WebElement endday;
	
	@FindBy(id = "date_fin_month")
	private WebElement endmonth;
	
	@FindBy(id = "date_fin_year")
	private WebElement endyear;
	
	
	
	@FindBy(xpath = "//input[@value='Create leave request']")
	private WebElement createLeavebutton;

	public WebElement getLeavedropdown() {
		return leavedropdown;
	}
	
	
	public WebElement getSickleavetypeoptions() {
		return sickleavetypeoptions;
	}

	public WebElement getOtherleavetypeoptions() {
		return otherleavetypeoptions;
	}

	public WebElement getPaidleavetypeoptions() {
		return paidleavetypeoptions;
	}


	public WebElement getStartdate() {
		return startdate;
	}

	

	public WebElement getEnddatebutton() {
		return enddatebutton;
	}


	public WebElement getEnddate() {
		return endday;
	}


	public WebElement getEndmonth() {
		return endmonth;
	}


	public WebElement getEndyear() {
		return endyear;
	}


	public WebElement getCreateLeavebutton() {
		return createLeavebutton;
	}
	
	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib =new WebDriverUtility();
	
	public void createLeaveRequest() {
		
		wlib.waitforElementTobeLoaded(driver, leavedropdown);
		leavedropdown.click();
		sickleavetypeoptions.click();
		startdatebutton.click();
		
		String addEndDate = jlib.getRequiredDate(3);
		wlib.toSendDatabyJS(driver, enddatebutton ,endday, endmonth, endyear, addEndDate );
		
//		driver.findElement(By.xpath("//a[@data-date='"+addEndDate+"']"));
		

		createLeavebutton.click();
	}
	

}
