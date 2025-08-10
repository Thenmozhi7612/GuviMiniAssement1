package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.thinkingtester.pages.RegisterPage;
import com.thinkingtester.utils.BaseTest;

public class RegisterTests extends BaseTest{
	
	 @Test(dataProvider = "registerData")
	    public void testUserRegistration(String firstName, String lastName, String email, String password,
	                                     String confirmPassword, String expectedMessage, boolean shouldRedirectToLogin) {

	        RegisterPage registerPage = new RegisterPage(driver);
	        registerPage.openRegisterForm();
	        registerPage.register(firstName, lastName, email, password, confirmPassword);

	        if (shouldRedirectToLogin) {
	            Assert.assertTrue(registerPage.isOnLoginPage(), "User was not redirected to login page.");
	        } else {
	            Assert.assertTrue(registerPage.getErrorMessage().contains(expectedMessage),
	                    "Expected error: " + expectedMessage);
	        }
	    }

	    @DataProvider(name = "registerData")
	    public Object[][] getRegisterData() {
	        return new Object[][]{
	            // Valid registration
	            {"Test", "User", "testuser_" + System.currentTimeMillis() + "@example.com", "Pass@123", "Pass@123", "", true},

	            // Already registered email
	            {"Test", "User", "existing@example.com", "Pass@123", "Pass@123", "Email already exists", false},

	            // Blank fields
	            {"", "", "", "", "", "required", false},

	            // Password mismatch
	            {"Test", "User", "mismatch@example.com", "Pass@123", "Pass@321", "Passwords do not match", false},

	            // Invalid email format
	            {"Test", "User", "invalidemail@", "Pass@123", "Pass@123", "valid email", false}
	        };
	    }

}
