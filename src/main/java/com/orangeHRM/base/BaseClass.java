package com.orangeHRM.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import com.orangeHRM.actionDriver.ActionDriver;
import com.orangeHRM.utilities.ExtentManager;

public class BaseClass {

	protected static Properties prop;
	//protected static WebDriver driver;
	//private static ActionDriver actionDriver;
	
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver=new ThreadLocal<>();
	
	
	@BeforeSuite
	public void loadconfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		
		//Start the ExtentReport
		ExtentManager.getReporter();
	}
	
	@BeforeMethod
	public synchronized void setUp() {
		launchBrowser();
		configureBrowser();
		staticwait(2);
		/*//Initialize action driver only once
		if(actionDriver==null) {
		actionDriver=new ActionDriver(driver);
		System.out.println("Action driver instance is created");
		}*/
		
		//Initialize ActionDriver for current Thread
		actionDriver.set(new ActionDriver(getDriver()));
	}

	private synchronized void launchBrowser() {
		String browser = prop.getProperty("browser", "chrome");
		if(browser.equalsIgnoreCase("chrome")) {
			//driver= new ChromeDriver();
			driver.set(new ChromeDriver());
			ExtentManager.registerDriver(getDriver());
		}else if(browser.equalsIgnoreCase("firefox")) {
			//driver=new FirefoxDriver();
			driver.set(new FirefoxDriver());
			ExtentManager.registerDriver(getDriver());
		}else if(browser.equalsIgnoreCase("edge")){
			//driver=new EdgeDriver();
			driver.set(new EdgeDriver());
			ExtentManager.registerDriver(getDriver());
		}else {
			throw new IllegalArgumentException("Browser nor supported");
		}
	}

	private void configureBrowser() {
		int implicitWait = Integer.parseInt(prop.getProperty("implicitwait", "10"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		getDriver().manage().window().maximize();
		try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Fail to navigate to url");
		}
	}

	@AfterMethod
	public synchronized void tearDown() {
		if (getDriver() != null) {
			try {
				getDriver().quit();
			} catch (Exception e) {
				System.out.println("unable to quit the driver");
			}
		}
		System.out.println("Webdriver instance is closed");
		//driver=null;
		//actionDriver=null;
		driver.remove();
		actionDriver.remove();
		ExtentManager.endTest();
	}
	
	/* public WebDriver getDriver(){	
		return driver;
	}
	*/
	public static WebDriver getDriver(){
			if(driver.get()==null) {			
			System.out.println("Webdribver not initiased");
			throw new IllegalStateException("Webdriver not initiased");
		}
		return driver.get();
	}
	
	public static ActionDriver getactionDriver(){
		if(actionDriver.get()==null) {			
		System.out.println("Actiondriver not initiased");
		throw new IllegalStateException("Actiondriver not initiased");
		}
		return actionDriver.get();
	}
	
	
	
	public void setDriver(WebDriver driver){
		this.driver=(ThreadLocal<WebDriver>) driver;
	}
	
   	
	public void staticwait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}
