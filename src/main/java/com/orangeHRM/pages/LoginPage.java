package com.orangeHRM.pages;

import org.openqa.selenium.By;


import com.orangeHRM.actionDriver.ActionDriver;
import com.orangeHRM.base.BaseClass;

public class LoginPage {
	private ActionDriver actiondriver;
	
	private By userNameField=By.name("username");
	private By passwordField=By.cssSelector("input[type='password']");
	private By loginButton=By.xpath("//button[text()=' Login ']");
	private By errorMessage=By.xpath("//p[text()='Invalid credentials']");
	
	/*public LoginPage(WebDriver driver) {
		this.actiondriver=new ActionDriver(driver);
	}*/
	
	public LoginPage() {
		this.actiondriver=BaseClass.getactionDriver();
	}
	
	public void Login(String username,String password) {
		actiondriver.enterText(userNameField,username);
		actiondriver.enterText(passwordField, password);
		actiondriver.click(loginButton);
	}
	
	public boolean isErrorMessageDisplayed() {
		return actiondriver.isDisplayed(errorMessage);
	}

}
