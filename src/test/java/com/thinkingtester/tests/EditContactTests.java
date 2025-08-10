package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.thinkingtester.pages.EditContactPage;
import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.utils.BaseTest;

public class EditContactTests extends BaseTest{
	
	private EditContactPage editPage;

    @BeforeClass
    public void setUpTest() {
        driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
        new LoginPage(driver).login("yourEmail@example.com", "yourPassword");
        editPage = new EditContactPage(driver);
    }

    @Test(priority = 1)
    public void testEditContactSuccessfully() {
        editPage.clickEditButton();
        editPage.updateEmail("updatedemail@example.com");
        editPage.updatePhone("9876543210");
        editPage.clickSubmit();

        Assert.assertTrue(editPage.getEmailValue().equals("updatedemail@example.com"));
        Assert.assertTrue(editPage.getPhoneValue().equals("9876543210"));
    }

    @Test(priority = 2)
    public void testCancelEdit() {
        editPage.clickEditButton();
        editPage.updateEmail("shouldnotchange@example.com");
        editPage.clickCancel();

        Assert.assertFalse(editPage.getEmailValue().equals("shouldnotchange@example.com"));
    }

    @Test(priority = 3)
    public void testValidationOnMissingLastName() {
        editPage.clickEditButton();
        editPage.clearLastName();
        editPage.clickSubmit();

        Assert.assertTrue(editPage.isValidationErrorDisplayed("Last Name is required"));
    }

}
