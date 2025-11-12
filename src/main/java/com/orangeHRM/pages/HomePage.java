package com.orangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangeHRM.actionDriver.ActionDriver;
import com.orangeHRM.base.BaseClass;
public class HomePage {

	private ActionDriver actiondriver;
	
	private By adminTab=By.xpath("span[text()='Admin']");
	private By userIdButton=By.className("oxd-userdropdown-name");
	private By logoutButton=By.xpath("//a[text()='Logout']");
	private By orahneHRMLogo=By.xpath("//div[@class='oxd-brand-banner']/img");
	
	/*public HomePage(WebDriver driver) {
		this.actiondriver=new ActionDriver(driver);
	}*/
	
	public HomePage() {
		this.actiondriver=BaseClass.getactionDriver();
	}
	
	public boolean isAdminTabVisible() {
		return actiondriver.isDisplayed(adminTab);
	}
	
	public boolean verifyOrangeHRMLogo() {
		return actiondriver.isDisplayed(orahneHRMLogo);
	}
	
	public void logout() {
		actiondriver.click(userIdButton);
		actiondriver.click(logoutButton);
	}
}
