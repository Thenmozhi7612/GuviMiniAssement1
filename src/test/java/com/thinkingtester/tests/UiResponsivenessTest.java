package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.pages.UiResponsivenessPage;
import com.thinkingtester.utils.BaseTest;

public class UiResponsivenessTest extends BaseTest {
	
	UiResponsivenessPage uiPage;

	    @BeforeMethod
	    public void setUp() {
	        driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
	        new LoginPage(driver).login("yourEmail@example.com", "yourPassword");
	        uiPage = new UiResponsivenessPage(driver);
	    }

	    @Test
	    public void testFieldAlignmentOnAddContactForm() {
	        uiPage.openAddContactForm();
	        Assert.assertTrue(uiPage.areFieldsAligned(), "Fields and buttons are not properly aligned.");
	    }

	    @Test
	    public void testToastMessageAfterAddingContact() {
	        uiPage.openAddContactForm();
	        uiPage.addDummyContact();
	        Assert.assertTrue(uiPage.isSuccessToastVisible(), "Success toast or indicator not visible.");
	    }

}
