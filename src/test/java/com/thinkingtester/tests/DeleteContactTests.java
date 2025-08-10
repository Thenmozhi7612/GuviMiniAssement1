package com.thinkingtester.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.thinkingtester.pages.DeleteContactPage;
import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.utils.BaseTest;

public class DeleteContactTests extends BaseTest{
	
	DeleteContactPage deletePage;

    @BeforeMethod
    public void setUpTest() {
        driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
        new LoginPage(driver).login("yourEmail@example.com", "yourPassword");
        deletePage = new DeleteContactPage(driver);
    }

    @Test
    public void testDeleteContact() {
        // Add a contact first if required, or ensure at least one is present.

        String deletedContactName = driver.findElement(By.xpath("(//div[@class='contactTableRow'])[1]//span")).getText();

        deletePage.clickFirstDeleteIcon();
        Assert.assertTrue(deletePage.isConfirmationPopupPresent(), "Confirmation popup not shown.");

        deletePage.confirmDelete();

        // Refresh to validate persistence
        driver.navigate().refresh();
        Assert.assertTrue(deletePage.isContactDeleted(deletedContactName), "Contact was not deleted.");
    }

}
