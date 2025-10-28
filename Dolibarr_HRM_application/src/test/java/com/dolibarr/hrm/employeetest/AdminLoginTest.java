package com.dolibarr.hrm.employeetest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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
import com.dolibarr.hrm.objectrepositoryutility.NewEmployeePage;

/**
 * @author Sridharan R
 */
public class AdminLoginTest extends BaseClass {

	FileUtility flib = new FileUtility();
	ExcelUtility elib = new ExcelUtility();
	WebDriverUtility wlib = new WebDriverUtility();

	@Test(groups = "integration")
	public void createEmployeeTest() throws Throwable {

		String ADMINUSERNAME =System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		String ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);

		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();

		HRMPage hrm = new HRMPage(driver);
		hrm.getNewEmployeLink().click();

		NewEmployeePage nep = new NewEmployeePage(driver);
		nep.fillEmployeedetails();
		hrm.clickEmployeeList();

		String actualname = driver
				.findElement(By.xpath("//span[contains(.,'" + elib.getDataFromExcelFile("Employee", 1, 4) + "')]"))
				.getText();

		Assert.assertTrue(actualname.contains(elib.getDataFromExcelFile("Employee", 1, 4)));
		Reporter.log("employee is created");
	}
	
	@Test(groups = "integration")
	public void deleteEmployeeTest() throws Throwable {

		String ADMINUSERNAME = System.getProperty("adminusername", flib.getDataFromPropertyFile("adminusername"));
		String ADMINPASSWORD = System.getProperty("adminpassword", flib.getDataFromPropertyFile("adminpassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);

		HomePage hp = new HomePage(driver);
		hp.getHrmButton().click();

		HRMPage hrm = new HRMPage(driver);
		hrm.getNewEmployeLink().click();

		NewEmployeePage nep = new NewEmployeePage(driver);
		String lastname = nep.fillEmployeedetails(); // store the unique lastname
		String LOGINID = nep.getLoginId().getText();
		hrm.clickEmployeeList();

		ListPage lsp = new ListPage(driver);

		lsp.clickonEmployeeName(LOGINID);
		WebElement DELETEMESSAGE = lsp.getDeleteMessage();
		String messagetest = DELETEMESSAGE.getText();
		System.out.println(messagetest);
		Thread.sleep(4000);

		Assert.assertTrue(messagetest.contains("deleted"));
		Reporter.log("Employee deleted" + " " + lastname, true);

	}


	@Test(groups = "smoke")
	public void invalidLogin() throws Throwable {
		
		String INVALIDUSERNAME = System.getProperty("invalidusername", flib.getDataFromPropertyFile("invalidusername"));
		String INVALIDPASSWORD =  System.getProperty("invalidusername",flib.getDataFromPropertyFile("invalidpassword"));
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(INVALIDUSERNAME, INVALIDPASSWORD);

		 String errorMsg = lp.getInvalidMessage().getText();
		System.out.println(errorMsg);
		
		Assert.assertTrue(errorMsg.contains("Bad value"));
		Reporter.log("Invalidusername or password error msg is displayed",true);
		driver.quit();
		
	}

}
