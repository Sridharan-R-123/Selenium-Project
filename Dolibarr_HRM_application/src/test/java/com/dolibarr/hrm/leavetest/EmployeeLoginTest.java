package com.dolibarr.hrm.leavetest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.dolibarr.hrm.baseutility.BaseClass;
import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.fileutility.FileUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;
import com.dolibarr.hrm.objectrepositoryutility.HRMPage;
import com.dolibarr.hrm.objectrepositoryutility.HomePage;
import com.dolibarr.hrm.objectrepositoryutility.ListPage;
import com.dolibarr.hrm.objectrepositoryutility.LoginPage;
import com.dolibarr.hrm.objectrepositoryutility.NewExpensePage;
import com.dolibarr.hrm.objectrepositoryutility.NewLeavePage;

/**
 * @author Sridharan R
 */
public class EmployeeLoginTest extends BaseClass {

	FileUtility flib = new FileUtility();
	WebDriverUtility wlib = new WebDriverUtility();
	ExcelUtility elib = new ExcelUtility();

	@Test(groups = "system")
	public void approveExpenseTest() throws Throwable {
		String EMPLOYEEUSERNAME = System.getProperty("employeeusername",
				flib.getDataFromPropertyFile("employeeusername"));
		String EMPLOYEEPASSWORD = System.getProperty("employeepassword",
				flib.getDataFromPropertyFile("employeepassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		HRMPage hrm = new HRMPage(driver);
		wlib.toMouseHover(driver, hrm.getNewExpenseLink());
		hrm.getNewExpenseLink().click();
		NewExpensePage nexp = new NewExpensePage(driver);
		nexp.createExpense();

		hp.logout();

		String ADMINUSERNAME = System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		String ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);
		hrm.clickExpenseList();
		ListPage lsp = new ListPage(driver);
		lsp.getExpenseRefId().click();
		nexp.getValidateandSubmitButton().click();
		nexp.getYesButton().click();
		lsp.getApproveButton().click();
		lsp.getYesbutton().click();
		nexp.getPaidButton().click();

		hp.logout();

		EMPLOYEEUSERNAME = System.getProperty("employeeusername", flib.getDataFromPropertyFile("employeeusername"));
		EMPLOYEEPASSWORD = System.getProperty("employeepassword", flib.getDataFromPropertyFile("employeepassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		hp = new HomePage(driver);
		hp.getHrmButton().click();
		hrm = new HRMPage(driver);
		hrm.getExpenseList().click();
		String expenseStatus = nexp.getExpenseStatus().getText();
		Assert.assertTrue(expenseStatus.contains("Paid"));
		Reporter.log("Expense has Approved and Paid", true);
//
//		hp.logout();
//
//		ADMINUSERNAME = flib.getDataFromPropertyFile("adminusername");
//		ADMINPASSWORD = flib.getDataFromPropertyFile("adminpassword");
//		lp = new LoginPage(driver);
//		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);
//		hrm.clickExpenseList();
//		lsp = new ListPage(driver);
//		lsp.getExpenseRefId().click();
//		nexp.deleteExpense();

	}

	@Test(groups = "integration", priority = 2)
	public void createLeaveTest() throws Throwable {

		String EMPLOYEEUSERNAME = System.getProperty("employeeusername",
				flib.getDataFromPropertyFile("employeeusername"));
		String EMPLOYEEPASSWORD = System.getProperty("employeepassword",
				flib.getDataFromPropertyFile("employeepassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		HRMPage hrm = new HRMPage(driver);
		hrm.getNewleavelink().click();
//		wlib.toClickonElementbyJS(driver, hrm.getNewleavelink());
		NewLeavePage nlp = new NewLeavePage(driver);
		nlp.createLeaveRequest();

		hrm.clickLeaveList();

		String actualleave = driver.findElement(By.xpath("//span[contains(. ,'sridharan R')]")).getText();
		System.out.println(actualleave);

		Assert.assertTrue(actualleave.contains(elib.getDataFromExcelFile("Employee", 1, 4)));
		Reporter.log("Leave List contains " + actualleave + " request", true);
	}

	@Test(groups = "system", priority = 1)
	public void cancelApproveLeave() throws Throwable {
		String EMPLOYEEUSERNAME = System.getProperty("employeeusername",
				flib.getDataFromPropertyFile("employeeusername"));
		String EMPLOYEEPASSWORD = System.getProperty("employeepassword",
				flib.getDataFromPropertyFile("employeepassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		HRMPage hrm = new HRMPage(driver);
		hrm.getNewleavelink().click();
		NewLeavePage nlp = new NewLeavePage(driver);
		nlp.createLeaveRequest();

		hrm.clickLeaveList();
		ListPage lsp = new ListPage(driver);
		String id = lsp.getLeaveRefId().getText();
		System.out.println(id);

		hp.logout();

		String ADMINUSERNAME = System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		String ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);
		hp.getHrmButton().click();
		hrm.clickLeaveList();
		lsp.getLeaveRefId().click();
		lsp.getValidateButton().click();
		lsp.getYesbutton().click();
		lsp.getApproveButton().click();
		lsp.getYesbutton().click();

		hp.logout();

		EMPLOYEEUSERNAME = System.getProperty("employeeusername", flib.getDataFromPropertyFile("employeeusername"));
		EMPLOYEEPASSWORD = System.getProperty("employeepassword", flib.getDataFromPropertyFile("employeepassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		hp = new HomePage(driver);
		hp.getHrmButton().click();
		hrm = new HRMPage(driver);
		hrm.getLeaveList().click();

		String leaveStatus = lsp.getLeaveStatus().getText();
		Reporter.log("Leave has been approved" + leaveStatus, true);

		hp.logout();

		ADMINUSERNAME = System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);
		hp.getHrmButton().click();
		hrm.clickLeaveList();

		lsp.getLeaveRefId().click();
		lsp.getCancelButton().click();
		lsp.getYesbutton().click();
		lsp.getDraftbutton().click();
		lsp.getYesbutton().click();
		lsp.getLeaveDeleteButton().click();
		lsp.getYesbutton().click();

	}

	@Test(groups = "system", priority = 3)
	public void approveLeaveTest() throws Throwable {
		String EMPLOYEEUSERNAME = System.getProperty("employeeusername",
				flib.getDataFromPropertyFile("employeeusername"));
		String EMPLOYEEPASSWORD = System.getProperty("employeepassword",
				flib.getDataFromPropertyFile("employeepassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();
		HRMPage hrm = new HRMPage(driver);
		hrm.getNewleavelink().click();
		NewLeavePage nlp = new NewLeavePage(driver);
		nlp.createLeaveRequest();

		hrm.clickLeaveList();
		ListPage lsp = new ListPage(driver);
		String id = lsp.getLeaveRefId().getText();
		System.out.println(id);

		hp.logout();

		String ADMINUSERNAME = System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		String ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);
		hp.getHrmButton().click();
		hrm.clickLeaveList();
		lsp.getLeaveRefId().click();
		lsp.getValidateButton().click();
		lsp.getYesbutton().click();
		lsp.getApproveButton().click();
		lsp.getYesbutton().click();

		hp.logout();

		EMPLOYEEUSERNAME = System.getProperty("employeeusername", flib.getDataFromPropertyFile("employeeusername"));
		EMPLOYEEPASSWORD = System.getProperty("employeepassword", flib.getDataFromPropertyFile("employeepassword"));
		lp = new LoginPage(driver);
		lp.logintoEmployee(EMPLOYEEUSERNAME, EMPLOYEEPASSWORD);
		hp = new HomePage(driver);
		hp.getHrmButton().click();
		hrm = new HRMPage(driver);
		hrm.getLeaveList().click();

		String leaveStatus = lsp.getLeaveStatus().getText();

		Assert.assertTrue(leaveStatus.contains("Approved"));
		Reporter.log("Leave has approved", true);

	}

}
