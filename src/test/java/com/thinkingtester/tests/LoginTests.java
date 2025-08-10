package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.utils.BaseTest;

public class LoginTests extends BaseTest {
	
	 @DataProvider(name = "loginScenarios")
	    public Object[][] loginScenarios() {
	        return new Object[][]{
	                // 1. Valid credentials
	                {"validuser@example.com", "correctpassword", "success"},

	                // 2. Incorrect password
	                {"validuser@example.com", "wrongpassword", "Incorrect email or password"},

	                // 3. Empty fields
	                {"", "", "required"},

	                // 4. Invalid email format
	                {"user.com", "somepassword", "invalid email format"},

	                // 5. Password masking check will be done in a separate test
	        };
	    }

	    @Test(dataProvider = "loginScenarios")
	    public void testLogin(String email, String password, String expectedOutcome) {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.enterEmail(email);
	        loginPage.enterPassword(password);
	        loginPage.clickLogin();

	        switch (expectedOutcome) {
	            case "success":
	                Assert.assertTrue(loginPage.isOnContactPage(), "User should be redirected to contact list.");
	                break;

	            case "Incorrect email or password":
	                Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("incorrect")
	                                || loginPage.getErrorMessage().toLowerCase().contains("invalid"),
	                        "Expected error message for incorrect password.");
	                break;

	            case "required":
	                Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("required")
	                                || !loginPage.isOnContactPage(),
	                        "Validation message should appear for empty fields.");
	                break;

	            case "invalid email format":
	                Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("valid email"),
	                        "Should show email format validation error.");
	                break;
	        }
	    }

	    @Test
	    public void testPasswordFieldIsMasked() {
	        LoginPage loginPage = new LoginPage(driver);
	        Assert.assertTrue(loginPage.isPasswordMasked(), "Password input should be masked.");
	    }

}
