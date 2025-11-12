package com.orangeHRM.test;

import static org.testng.Assert.assertTrue;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.LoginPage;
import com.orangeHRM.utilities.DataProviders;
import com.orangeHRM.utilities.ExtentManager;


public class HomePageTest extends BaseClass{
	
	private LoginPage loginpage;
	private HomePage homepage;
	
	@BeforeMethod
	public void setUpPages() {
		loginpage =new LoginPage();
		homepage= new HomePage();
	}
	
	@Test(dataProvider="validlogindata",dataProviderClass=DataProviders.class)
	public void verifyOrangeHRMLogo(String username,String password) {
		loginpage.Login(username,password);
		ExtentManager.logSkip("Verifying logo is visible or not");
		Assert.assertTrue(homepage.verifyOrangeHRMLogo(),"Logo is not visible");
		ExtentManager.logStep("Validation successful" );
		homepage.logout();
		ExtentManager.logStep("Logged out successfully");
	}
}
