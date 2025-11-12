package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangeHRM.utilities.ApiUtility;
import com.orangeHRM.utilities.ExtentManager;
import com.orangeHRM.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class APITest {

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void verifyGetUserApi() {

		SoftAssert softassert = new SoftAssert();

		// step1: Define endpoint
		String endpoint = "https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep(endpoint);

		// step2: send Get request
		ExtentManager.logStep("Sending get request to API");
		Response response = ApiUtility.sendGetResponse(endpoint);

		// step3: validate sesponse code
		ExtentManager.logStep("Validate for status code");
		boolean isStatusCodeValid = ApiUtility.verifyStatusCode(response, 201);
		softassert.assertTrue(isStatusCodeValid);

		if (isStatusCodeValid)
			ExtentManager.logStepValidationForAPI("Status code validation passed!");
		else
			ExtentManager.logFailureAPI("Status code validation failed!");

		// step 4: validate username
		ExtentManager.logStep("Validating response body of username");
		String userName = ApiUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);

		softassert.assertTrue(isUserNameValid, "Username is not valid");

		if (isUserNameValid)
			ExtentManager.logStepValidationForAPI("Username  validation passed!");
		else
			ExtentManager.logFailureAPI("Username validation failed!");

		// step 4: validate email
		ExtentManager.logStep("Validating response body of username");
		String email = ApiUtility.getJsonValue(response, "username");
		boolean isEmailNameValid = "Bret".equals(email);

		softassert.assertTrue(isEmailNameValid, "Email is not valid");

		if (isEmailNameValid)
			ExtentManager.logStepValidationForAPI("Email  validation passed!");
		else
			ExtentManager.logFailureAPI("Email validation failed!");

		softassert.assertAll();
	}

}
