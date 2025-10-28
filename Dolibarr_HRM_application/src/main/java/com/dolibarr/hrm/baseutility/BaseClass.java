package com.dolibarr.hrm.baseutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.dolibarr.hrm.generi.databaseutility.DatabaseUtility;
import com.dolibarr.hrm.generic.fileutility.ExcelUtility;
import com.dolibarr.hrm.generic.fileutility.FileUtility;
import com.dolibarr.hrm.generic.webdriverutility.JavaUtility;
import com.dolibarr.hrm.generic.webdriverutility.UtilityClassObject;
import com.dolibarr.hrm.generic.webdriverutility.WebDriverUtility;
import com.dolibarr.hrm.objectrepositoryutility.HomePage;

/**
 * @author Sridharan R
 */
public class BaseClass {

	public WebDriver driver;
	public static WebDriver sdriver ; 

	DatabaseUtility dlib = new DatabaseUtility();
	FileUtility flib = new FileUtility();
	WebDriverUtility wlib = new WebDriverUtility();
	JavaUtility jlib = new JavaUtility();
	ExcelUtility elib = new ExcelUtility();
			
	
	//@Parameters("browser")
	@BeforeClass(groups= {"smoke","integration","system"},alwaysRun = true)
	public void beforeClasConfig(/*String browser*/) throws Throwable {

		String BROWSER = System.getProperty("browser",flib.getDataFromPropertyFile("browser"));
	
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		UtilityClassObject.setDriver(driver);
		UtilityClassObject.getDriver();
		wlib.toMaximize(driver);
		wlib.waitForPageLoaded(driver);
		
	}

	@BeforeMethod(groups = {"smoke","integration","system"},alwaysRun = true)
	
	public void beforeMethodConfig() throws Throwable {
		String URL = System.getProperty("url", flib.getDataFromPropertyFile("url"));
		UtilityClassObject.getDriver().get(URL);

	}

	@AfterMethod(groups = {"smoke","integration","system"} , alwaysRun = true)
	public void afterMethodConfig(ITestResult result) {
		 if (result.getMethod().getMethodName().equals("invalidLogin")) {
	            System.out.println("Skipping logout for invalidLogin test.");
	        } else {
	            HomePage hp = new HomePage(driver);
	            hp.logout();
	        }
	}
	
	@AfterClass(groups = {"smoke","integration","system"},alwaysRun = true)
	public void afterClassConfig() {
		UtilityClassObject.getDriver().quit();
		
	}
	
}
