package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.orangeHRM.base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.LoginPage;
import com.orangeHRM.utilities.DataProviders;
import com.orangeHRM.utilities.ExtentManager;

public class LoginPageTest extends BaseClass {
	
	private LoginPage loginpage;
	private HomePage homepage;
	
	@BeforeMethod
	public void setUpPages() {
		loginpage =new LoginPage();
		homepage= new HomePage();
	}
	
	@Test(dataProvider="validlogindata",dataProviderClass=DataProviders.class)
	public void verifyvalidLoginTest(String username,String password) {
		loginpage.Login(username,password);
		ExtentManager.logStep("Validation successful");
		Assert.assertTrue(homepage.isAdminTabVisible(),"Admin tab should be visible");
		homepage.logout();
		ExtentManager.logStep("Logged out successfully");
		
		staticwait(2);		
	}
	
	@Test(dataProvider="invalidlogindata",dataProviderClass=DataProviders.class)
	public void verifyinvalidLoginTest(String username,String password) {
		loginpage.Login(username,password);
		ExtentManager.logStep("Validation not successful");
		Assert.assertTrue(homepage.isAdminTabVisible(),"Admin tab should not be visible");
		homepage.logout();
		ExtentManager.logStep("Logged out successfully");
		
		staticwait(2);		
	}

}
