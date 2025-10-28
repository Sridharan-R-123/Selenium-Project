package com.dolibarr.hrm.generic.webdriverutility;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * @author Sridharan R
 * 
 *         This class consists of methods such as maximize, minimize,implict
 *         wait,explict wait, to hadle mouse actions,tohandledropdown, and javascript exceutor methods
 *        
 */

public class WebDriverUtility {
	
	/**
	 * This method used to maximize the browser provided driver
	 * 
	 * @param driver
	 */

	public void toMaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * This method used to wait until webpage loaded(implictily wait) provided
	 * driver
	 * 
	 * @param driver
	 */
	public void waitForPageLoaded(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	/**
	 * 
	 * This method used to wait until element to be clickable(explicit wait)
	 * provided driver,element
	 * 
	 * @param driver
	 * @param element
	 */
	
	public void waitforElementTobeLoaded(WebDriver driver, WebElement element){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf( element));
	}
	

	/**
	 * 
	 * This method used to wait until element to be clickable(explicit wait)
	 * provided driver,element
	 * 
	 * @param driver
	 * @param element
	 */
	public void waitfortElementToBeClickable(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	/**
	 * This method is used to handle Dropdown using visibiletext provided Dropdown
	 * element and text
	 * @param element
	 * @param text
	 */
	
	public void selectByElement(WebElement element , String text) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	
	/**
	 * This method is use to click on element by using javascript executor.
	 * @param driver
	 * @param element
	 */
	
	public void toClickonElementbyJS(WebDriver driver , WebElement element) {
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}
	
	/**
	 * This method is used to send value to the textfield by using javascript executor.
	 * @param driver
	 * @param element
	 * @param day
	 * @param month
	 * @param year
	 * @param date
	 */
	public void toSendDatabyJS(WebDriver driver, WebElement element, WebElement day, WebElement month, WebElement year, String date) {
		String[] parts = date.split("/"); 
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "arguments[0].value='" + date + "';" +
            "arguments[1].value='" + parts[0] + "';" +
            "arguments[2].value='" + parts[1] + "';" +
            "arguments[3].value='" + parts[2] + "';" +
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
            element, day, month, year);
	}
	
	/**
	 * This method is used to do scrolling action by using javascript exceutor.
	 * @param driver
	 * @param element
	 */
	public void scrollintoViewJS(WebDriver driver , WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	/**
	 * This method used to perform Mouse Hover actions provided driver and element
	 * @param driver
	 * @param element
	 */
	
	public void toMouseHover(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}
	
	/**
	 * This method used to perform scrolling actions on webpage
	 * @param driver
	 * @param x
	 * @param y
	 */
	public void movebyAmount(WebDriver driver , int x , int y) {
		Actions action = new Actions(driver);
		action.scrollByAmount(x, y);
	}

	

}
