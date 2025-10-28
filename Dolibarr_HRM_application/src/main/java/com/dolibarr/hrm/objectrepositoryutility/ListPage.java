package com.dolibarr.hrm.objectrepositoryutility;




import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.webdriverutility.JavaUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class ListPage {

	WebDriver driver;

	public ListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//span[text()='Delete']")
	private WebElement deleteButton;

	public WebElement getDeleteButton() {
		return deleteButton;
	}
	
	@FindBy(xpath ="//button[.='Yes']")
	private WebElement yesbutton;
	
	
	public WebElement getYesbutton() {
		return yesbutton;
	}
	
	@FindBy(xpath = "//div[.='Record deleted']/ancestor::div[@class='jnotify-message']")
	private WebElement deleteMessage;
	
	

	public WebElement getDeleteMessage() {
		return deleteMessage;
	}
	
	@FindBy(xpath = "//a[@class='classforajaxtooltip']")
	private WebElement leaveRefId;
	
	@FindBy(xpath = "//a[.='Validate']")
	private WebElement validateButton;
	
	
	 @FindBy(xpath = "//a[.='Approve']")
	 private WebElement approveButton;
	 
	 
	public WebElement getValidateButton() {
		return validateButton;
	}


	public WebElement getApproveButton() {
		return approveButton;
	}


	public WebElement getLeaveRefId() {
		return leaveRefId;
	}
	
	
	@FindBy(xpath = "//span[@title='Approved']")
	private WebElement leaveStatus;	

	public WebElement getLeaveStatus() {
		return leaveStatus;
	}
	
	
	@FindBy(xpath = "//a[@class='classforajaxtooltip']")
	private WebElement expenseRefId;
	
	public WebElement getExpenseRefId() {
		return expenseRefId;
	}

	@FindBy(xpath = "//a[.='Cancel']")
	private WebElement cancelButton;
	
	@FindBy(xpath = "//a[.='Delete']")
	private WebElement leaveDeleteButton;
	
	public WebElement getCancelButton() {
		return cancelButton;
	}

	public WebElement getLeaveDeleteButton() {
		return leaveDeleteButton;
	}
	
	@FindBy(xpath = "//a[.='Back to draft']")
	private WebElement draftbutton;
	
	
	

	public WebElement getDraftbutton() {
		return draftbutton;
	}

	ExcelUtility elib = new ExcelUtility();
	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib = new WebDriverUtility();

	public void clickonEmployeeName(String lOGINID) {
//		String lastname = elib.getDataFromExcelFile("Employee", 1, 3) + jlib.getRandomNumber();
//		String firstname = elib.getDataFromExcelFile("Employee", 1, 4);

		WebElement employeename = driver.findElement(By.xpath("//span[contains(@class,'nopadding usertext') and contains(.,'"+lOGINID+"')]"));

		employeename.click();
		deleteButton.click();
		yesbutton.click();

	}
	


	
}
