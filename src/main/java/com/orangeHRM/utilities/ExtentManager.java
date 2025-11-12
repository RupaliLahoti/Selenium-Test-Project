package com.orangeHRM.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static Map<Long, WebDriver> driverMap = new HashMap<>();

	public synchronized static ExtentReports getReporter() {
		if (extent == null) {
			String reportpath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportpath);
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Operating Sysyem", System.getProperty("os.name"));
		}
		return extent;

	}

	// start test
	public synchronized static ExtentTest startTest(String testName) {
		ExtentTest extentTest = getReporter().createTest(testName);
		test.set(extentTest);
		return extentTest;
	}

	// End a test
	public synchronized static void endTest() {
		getReporter().flush();
	}

	// Get current thread's test
	public synchronized static ExtentTest getTest() {
		return test.get();
	}

	// Method to get name of current test
	public static String getTestName() {
		ExtentTest currentTest = getTest();
		if (currentTest != null)
			return currentTest.getModel().getName();
		else
			return "No test is active for this thread";
	}

	// Log a step
	public static void logStep(String logmessage) {
		getTest().info(logmessage);
	}

	// Log a step with screenshot
	public static void logStepWithSceenshot(WebDriver driver, String logmessage, String screenShotMessage) {
		getTest().pass(logmessage);
		// screenshot method
		attachScreenshot(driver, screenShotMessage);
	}

	// Log a step validation for API
	public static void logStepValidationForAPI(String logmessage) {
		getTest().pass(logmessage);

	}

	// Log a failure
	public static void logFailure(WebDriver driver, String logMessage, String screenShotMessage) {
		getTest().fail(logMessage);
		attachScreenshot(driver, screenShotMessage);
	}

	public static void logFailureAPI(String logMessage) {
		String colormessage = String.format("<span style='color:red;'>%s</span>", logMessage);
		getTest().fail(colormessage);

	}

	// Log a skip
	public static void logSkip(String logMessage) {
		getTest().skip(logMessage);
	}

	public synchronized static String takeScreenShot(WebDriver driver, String screenshotname) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyy-mm-dd_hh-mm-ss").format(new Date());
		String destPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/" + screenshotname + "_"
				+ timestamp + ".png";
		File finalPath = new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// convert screenshot into base64 for embedding in report
		String base64format = convertToBase64(src);
		return base64format;
	}

	// convert screenshot to base64
	public static String convertToBase64(File screenShotFile) {
		String base64format = "";
		byte[] FileContent;
		try {
			FileContent = FileUtils.readFileToByteArray(screenShotFile);
			base64format = Base64.getEncoder().encodeToString(FileContent);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return base64format;
	}

	// Attach screenshot to base64
	public synchronized static void attachScreenshot(WebDriver driver, String message) {
		try {
			String screenShotBase64 = takeScreenShot(driver, getTestName());
			getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder
					.createScreenCaptureFromBase64String(screenShotBase64).build());
		} catch (Exception e) {
			getTest().fail("Fail to attach screenshot" + message);
			e.printStackTrace();
		}
	}

	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);
	}

}
