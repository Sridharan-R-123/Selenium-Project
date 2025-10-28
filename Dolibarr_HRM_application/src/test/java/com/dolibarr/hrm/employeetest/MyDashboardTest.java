package com.dolibarr.hrm.employeetest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.dolibarr.hrm.baseutility.BaseClass;
import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.fileutility.FileUtility;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;
import com.dolibarr.hrm.objectrepositoryutility.HomePage;
import com.dolibarr.hrm.objectrepositoryutility.LoginPage;
import com.dolibarr.hrm.objectrepositoryutility.MyDashboardPage;
/**
 * @author Sridharan R
 */
public class MyDashboardTest extends BaseClass{
	
	FileUtility flib = new FileUtility();
	ExcelUtility elib = new ExcelUtility();
	WebDriverUtility wlib = new WebDriverUtility();

	@Test(groups = "smoke")
	public void myDashboardTest() throws Throwable {

		String ADMINUSERNAME = flib.getDataFromPropertyFile("adminusername");
		String ADMINPASSWORD = flib.getDataFromPropertyFile("adminpassword");
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);

		HomePage hp = new HomePage(driver);
		hp.getMyDashboardlink().click();
		MyDashboardPage dp = new MyDashboardPage(driver);
		dp.getDashLeaveLink().click();
		String expecteddata = driver.getTitle();
		String actualtitle = driver.findElement(By.xpath("//span[text()='Leaves']")).getText();
		Assert.assertTrue(expecteddata.contains(actualtitle));

	}

	
	@Test(groups = "smoke")
	public void clickonMyDashboard() throws Throwable {

		String ADMINUSERNAME = flib.getDataFromPropertyFile("adminusername");
		String ADMINPASSWORD = flib.getDataFromPropertyFile("adminpassword");
		LoginPage lp = new LoginPage(driver);
		lp.logintoEmployee(ADMINUSERNAME, ADMINPASSWORD);

		HomePage hp = new HomePage(driver);
		hp.getMyDashboardlink().click();
		MyDashboardPage dp = new MyDashboardPage(driver);
		dp.getDashExpenseLink().click();
		String expecteddata = driver.getTitle();

		Assert.assertTrue(expecteddata.equalsIgnoreCase("expense reports"));
		Reporter.log("Navigated to expense report page successfully", true);

	}
	

}
