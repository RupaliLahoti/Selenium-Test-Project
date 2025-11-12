package com.orangeHRM.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.utilities.ExtentManager;

public class TestListeners implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		ExtentManager.startTest(testName);
		ExtentManager.logStep("This is firstone");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		if(result.getTestClass().getName().toLowerCase().contains("page")) {
			ExtentManager.logStepWithSceenshot(BaseClass.getDriver(), "Test Pass Successfully", testName);
		}
		else if(result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logStepValidationForAPI("Test End:" + testName+"Testcase passed");
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		String failureMessage=result.getThrowable().getMessage();
		//ExtentManager.logStepWithSceenshot(BaseClass.getDriver(), "Test Pass Successfully", testName);
		ExtentManager.logStep(failureMessage);
		if(result.getTestClass().getName().toLowerCase().contains("Page")) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed", testName);
		}
		else
			if(result.getTestClass().getName().toLowerCase().contains("api")){
			ExtentManager.logFailureAPI("Test End"+testName+"Test Failed");
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		ExtentManager.logSkip("Test Skipped"+testName);
		}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ExtentManager.getReporter();
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ExtentManager.endTest();
	}

}
