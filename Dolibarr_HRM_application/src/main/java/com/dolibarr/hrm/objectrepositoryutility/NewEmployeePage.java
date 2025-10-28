package com.dolibarr.hrm.objectrepositoryutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.webdriverutility.JavaUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class NewEmployeePage {

	WebDriver driver;

	public NewEmployeePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "select2-civility_code-container")
	private WebElement titledropdown;

	@FindBy(xpath = "//li[.='Mr.']")
	private WebElement selecttitle;

	@FindBy(id = "lastname")
	private WebElement lastnametxtfield;

	@FindBy(id = "firstname")
	private WebElement firstnametxtfield;

	@FindBy(id = "select2-gender-container")
	private WebElement genderdropdown;

	@FindBy(xpath = "//li[.='Male']")
	private WebElement selectMalegender;

	@FindBy(xpath = "//li[.='Female']")
	private WebElement selectFemalegender;

	@FindBy(xpath = "//li[.='Other']")
	private WebElement selectOthergender;

	@FindBy(id = "select2-fk_user-container")
	private WebElement supervisordropdown;

	@FindBy(xpath = "//li[.=' System administrator']")
	private WebElement selectsupervisor;

	@FindBy(id = "select2-fk_user_expense_validator-container")
	private WebElement expensevalidatordropdown;

	@FindBy(xpath = "//li[.=' System administrator']")
	private WebElement selectexpensevalidator;

	@FindBy(id = "select2-fk_user_holiday_validator-container")
	private WebElement leavevalidatordropdown;

	@FindBy(xpath = "//li[.=' System administrator']")
	private WebElement selectleavevalidator;

	@FindBy(id = "password")
	private WebElement generatedpass;

	@FindBy(name = "email")
	private WebElement emailtxtfield;

	@FindBy(xpath = "//input[@value='Create user']")
	private WebElement createbutton;

	public WebElement getEmployeeloginid() {
		return employeeloginid;
	}

	public void setEmployeeloginid(WebElement employeeloginid) {
		this.employeeloginid = employeeloginid;
	}

	@FindBy(xpath = "//span[@class='clipboardCPValue']")
	private WebElement employeeloginid;

	@FindBy(xpath = "//a[@class='jnotify-close']")
	private WebElement xclosetag;

	public WebElement getXclosetag() {
		return xclosetag;
	}

	public void setXclosetag(WebElement xclosetag) {
		this.xclosetag = xclosetag;
	}

	public WebElement getTitledropdown() {
		return titledropdown;
	}

	public WebElement getLastnametxtfield() {
		return lastnametxtfield;
	}

	public WebElement getFirstnametxtfield() {
		return firstnametxtfield;
	}

	public WebElement getGenderdropdown() {
		return genderdropdown;
	}

	public WebElement getSupervisordropdown() {
		return supervisordropdown;
	}

	public WebElement getExpensevalidatordropdown() {
		return expensevalidatordropdown;
	}

	public WebElement getLeavevalidatordropdown() {
		return leavevalidatordropdown;
	}

	public WebElement getGeneratedpass() {
		return generatedpass;
	}

	public WebElement getEmailtxtfield() {
		return emailtxtfield;
	}

	public WebElement getSelecttitle() {
		return selecttitle;
	}

	public WebElement getSelectgender() {
		return selectMalegender;
	}

	public WebElement getSelectsupervisor() {
		return selectsupervisor;
	}

	public WebElement getSelectexpensevalidator() {
		return selectexpensevalidator;
	}

	public WebElement getSelectleavevalidator() {
		return selectleavevalidator;
	}

	public WebElement getCreatebutton() {
		return createbutton;
	}

	public WebElement getSelectMalegender() {
		return selectMalegender;
	}

	public WebElement getSelectFemalegender() {
		return selectFemalegender;
	}

	public WebElement getSelectOthergender() {
		return selectOthergender;
	}
	
	@FindBy(xpath = "//span[@class='clipboardCPValue']")
	private WebElement loginId;
	
	
	public WebElement getLoginId() {
		return loginId;
	}

	public WebDriverUtility getWlib() {
		return wlib;
	}

	public JavaUtility getJlib() {
		return jlib;
	}

	ExcelUtility elib = new ExcelUtility();
	WebDriverUtility wlib = new WebDriverUtility();
	JavaUtility jlib = new JavaUtility();

	public String fillEmployeedetails() throws IOException, Throwable {
		
		String lastname = elib.getDataFromExcelFile("Employee", 1, 3) + jlib.getRandomNumber();
		String firstname = elib.getDataFromExcelFile("Employee", 1, 4);
		
		

		titledropdown.click();
		wlib.waitforElementTobeLoaded(driver, selecttitle);

		selecttitle.click();
		lastnametxtfield.sendKeys(lastname);
		firstnametxtfield.sendKeys(firstname);
		genderdropdown.click();
		selectMalegender.click();
		supervisordropdown.click();
		selectsupervisor.click();
		expensevalidatordropdown.click();
		selectexpensevalidator.click();
		leavevalidatordropdown.click();
		selectleavevalidator.click();
		String password = getGeneratedpass().getText();
		elib.getDataBacktoExcel("Employee", 1, 10, password);
		emailtxtfield.sendKeys(elib.getDataFromExcelFile("Employee", 1, 9) + jlib.getRandomNumber() + "@gmail.com");
		createbutton.click();

		String loginid = getEmployeeloginid().getText();
		System.out.println(loginid);
		elib.getDataBacktoExcel("Employee", 1, 11, loginid);
		xclosetag.click();
		
		return lastname;
		
		

	}

}
