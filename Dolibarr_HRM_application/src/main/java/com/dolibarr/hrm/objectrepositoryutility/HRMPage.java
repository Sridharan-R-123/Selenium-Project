package com.dolibarr.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class HRMPage {

	WebDriver driver;

	public HRMPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@title='New employee']")
	private WebElement newEmployeLink;
	
	@FindBy(xpath = "//div[@class='menu_contenu menu_contenu_user_list']//child::a[text()='List']")
	private WebElement employeeList;

	@FindBy(xpath = "//a[@title='New' and contains(@href,'holiday')]")
	private WebElement newleavelink;

	@FindBy(xpath = "//div[@class='menu_contenu menu_contenu_holiday_list']//child::a[text()='List']")
	private WebElement leaveList;

	@FindBy(xpath = "//a[@title='New' and contains(@href,'expensereport')]")
	private WebElement newExpenseLink;
	
	@FindBy(xpath = "//a[@title='List' and contains(@href,'expensereport')]")
	private WebElement expenseList;
	
		
	
	
	public WebElement getNewEmployeLink() {
		return newEmployeLink;
	}

	public WebElement getEmployeeList() {
		return employeeList;
	}

	public WebElement getNewleavelink() {
		return newleavelink;
	}

	public WebElement getLeaveList() {
		return leaveList;
	}

	public WebElement getNewExpenseLink() {
		return newExpenseLink;
	}

	public WebElement getExpenseList() {
		return expenseList;
	}

	WebDriverUtility wlib = new WebDriverUtility();

	public void clickEmployeeList() {

		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		employeeList.click();
		
	}
	
	public void clickLeaveList() {

		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		leaveList.click();
		
	}
	
	public void clickExpenseList() {
		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		expenseList.click();
	}
	
	

}
