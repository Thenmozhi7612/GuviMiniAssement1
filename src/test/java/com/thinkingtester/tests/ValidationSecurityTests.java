package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.pages.ValidationSecurityPage;
import com.thinkingtester.utils.BaseTest;

public class ValidationSecurityTests extends BaseTest {
	
	 ValidationSecurityPage valPage;

	    @BeforeMethod
	    public void setup() {
	        driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
	        new LoginPage(driver).login("yourEmail@example.com", "yourPassword");
	        valPage = new ValidationSecurityPage(driver);
	        valPage.openAddContactForm();
	    }

	    @Test
	    public void testMaxCharacterLimitInFirstName() {
	        String longName = "A".repeat(350);  // 350+ characters
	        valPage.enterFirstName(longName);
	        valPage.enterLastName("Test");
	        valPage.submitForm();

	        String value = valPage.getFirstNameFieldValue();
	        Assert.assertTrue(value.length() <= 300, "First Name field accepts more than 300 characters.");
	    }

	    @Test
	    public void testUnicodeAndEmojiInAddress() {
	        String unicodeAddress = "123 🌟 Emoji St, 東京 Japan";
	        valPage.enterFirstName("Emoji");
	        valPage.enterLastName("Test");
	        valPage.enterAddress(unicodeAddress);
	        valPage.submitForm();

	        String value = valPage.getAddressValue();
	        Assert.assertTrue(value.contains("🌟") && value.contains("東京"), "Unicode or emojis not accepted/displayed correctly.");
	    }

}
