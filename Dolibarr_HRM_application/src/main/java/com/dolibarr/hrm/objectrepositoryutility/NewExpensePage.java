package com.dolibarr.hrm.objectrepositoryutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.webdriverutility.JavaUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;

public class NewExpensePage {
	
	WebDriver driver;
	
	public NewExpensePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@id='date_debutButtonNow']")
	private WebElement expenseStartDate;
	
	@FindBy(xpath = "//button[@id='date_finButtonNow']")
	private WebElement expenseEndDate;
	
	@FindBy(xpath = "//input[@value='Create expense report']")
	private WebElement createExpenseButton;
	

	@FindBy(id="dateButtonNow")
	private WebElement docDateButton;
	
	@FindBy(xpath ="//span[@id='select2-fk_c_type_fees-container']")
	private WebElement expenseTypeDropDown;
	
	@FindBy(xpath = "//li[.='Transportation']")
	private WebElement expenseTypeOptions;
	
	@FindBy(xpath = "//input[@id='value_unit']")
	private WebElement amounttxtField;
	
	@FindBy(name = "add")
	private WebElement addButton;
	
	@FindBy(xpath = "//a[.='Validate and submit for approval']")
	private WebElement validateandSubmitButton;
	
	@FindBy(xpath = "//a[contains(text(),\"Classify 'Paid'\")]")
	private WebElement paidButton;
	
	@FindBy(xpath = "//a[.=\"Classify 'Unpaid'\"]")
	private WebElement unpaidButton;
	
	@FindBy(xpath = "//a[contains(@class,'butActionDelete') and contains(.,'Delete')]")
	private WebElement deleteButton;
	
	
	public WebElement getUnpaidButton() {
		return unpaidButton;
	}

	public WebElement getDeleteButton() {
		return deleteButton;
	}

	public WebElement getPaidButton() {
		return paidButton;
	}

	public WebElement getAmounttxtField() {
		return amounttxtField;
	}

	public WebElement getAddButton() {
		return addButton;
	}

	public WebElement getValidateandSubmitButton() {
		return validateandSubmitButton;
	}

	public WebElement getDocDateButton() {
		return docDateButton;
	}

	public WebElement getExpenseTypeDropDown() {
		return expenseTypeDropDown;
	}

	public WebElement getExpenseTypeOptions() {
		return expenseTypeOptions;
	}

	public WebElement getExpenseStartDate() {
		return expenseStartDate;
	}

	public WebElement getExpenseEndDate() {
		return expenseEndDate;
	}

	public WebElement getCreateExpenseButton() {
		return createExpenseButton;
	}
	
	@FindBy(xpath = "//button[text()='Yes']")
	private WebElement yesButton;
	
	
	
	public WebElement getYesButton() {
		return yesButton;
	}
	
	public WebElement getExpenseStatus() {
		return expenseStatus;
	}


	@FindBy(xpath = "//span[.='Paid']")
	private WebElement expenseStatus;
	
	

	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib =new WebDriverUtility();
	ExcelUtility elib = new ExcelUtility();
	
	ListPage lsp = new ListPage(driver);
	
	public void createExpense() throws IOException, Throwable {
		
		expenseStartDate.click();
		expenseEndDate.click();
		createExpenseButton.click();
		docDateButton.click();
		expenseTypeDropDown.click();
		expenseTypeOptions.click();
		amounttxtField.sendKeys(elib.getDataFromExcelFile("Expense", 1,3 ));
		addButton.click();
	}
	
	
	public void deleteExpense() {
		
		unpaidButton.click();
		yesButton.click();
		wlib.waitfortElementToBeClickable(driver, deleteButton);
		wlib.toClickonElementbyJS(driver, deleteButton);
//		wlib.scrollintoViewJS(driver, deleteButton);
//		deleteButton.click();
		yesButton.click();
		
	}
	
	
}
