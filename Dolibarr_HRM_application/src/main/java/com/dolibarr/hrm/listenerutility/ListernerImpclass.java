package com.dolibarr.hrm.listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.dolibarr.hrm.generic.webdriverutility.UtilityClassObject;

/**
 * @author Sridharan R
 * This Class contains Listener Implementation methods.
 */
public class ListernerImpclass implements ITestListener, ISuiteListener {

	public ExtentReports report;
	public static ExtentTest test;
	

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Reporte Configuration");
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report"+"_"+time+".html");
		spark.config().setDocumentTitle("HRM Test Suite Results");
		spark.config().setReportName("HRM Reports");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "windows-11");
		report.setSystemInfo("Browser", " chrome");

	}

	@Override
	public void onFinish(ISuite suite) {

		System.out.println("Report BackUp");
		report.flush();

	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		test = report.createTest(testName);
		UtilityClassObject.setTest(test);
		UtilityClassObject.getTest().log(Status.INFO, testName + "Started");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		
		UtilityClassObject.getTest().log(Status.INFO, testname+"====>Passed<====");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.getDriver();
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		UtilityClassObject.setTest(test);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(filepath,testName+"_"+time);
		UtilityClassObject.getTest().log(Status.FAIL,testName+ "====>Failed<===");

	}

	

}
