package com.orangeHRM.actionDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.utilities.ExtentManager;

public class ActionDriver {
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	private void waitforElementToBeClickable(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by));		
	}
	
	private void waitforElementToBeVisible(By by) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	
	public void click(By by) {
		try {
			waitforElementToBeClickable(by);
			driver.findElement(by).click();
			ExtentManager.logStep("Clicked an element");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			ExtentManager.logFailure(BaseClass.getDriver(),"unable To click element", null);
		}
		
	}
		
	public void enterText(By by,String value) {
		try {
			waitforElementToBeVisible(by);
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
			ExtentManager.logStep("Enter a text");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			ExtentManager.logFailure(BaseClass.getDriver(),"unable To enter text", value);
		}
	}
	
	public String getText(By by) {
		waitforElementToBeClickable(by);
		return driver.findElement(by).getText();
		
	}
	
	public boolean isDisplayed(By by) {
		try {
			waitforElementToBeVisible(by);
			ExtentManager.logStep("Element is displayed");
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			ExtentManager.logFailure(BaseClass.getDriver(),"Element is not displayed", "Element is displayed");
			return false;
		}
		
	}
	
	public void ScrollToElement(By by) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement element=driver.findElement(by);
		js.executeScript("arguement[0],scrollIntoView(true)", element);
	}
	
	public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
            webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete")
        );
    }
 }
