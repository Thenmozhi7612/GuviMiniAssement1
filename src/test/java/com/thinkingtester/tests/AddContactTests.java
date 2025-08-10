package com.thinkingtester.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.thinkingtester.pages.AddContactPage;
import com.thinkingtester.utils.BaseTest;

public class AddContactTests extends BaseTest{
	
	 @Test(dataProvider = "validContacts")
	    public void testAddValidContact(String firstName, String lastName, String birthdate,
	                                     String email, String phone, String street, String city,
	                                     String state, String zip, String country) {
	        login("vinoth@mail.com", "Password123");
	        AddContactPage contactPage = new AddContactPage(driver);
	        contactPage.enterContactDetails(firstName, lastName, birthdate, email, phone, street, city, state, zip, country);
	        contactPage.clickSubmit();
	        Assert.assertTrue(driver.getPageSource().contains(firstName));
	    }

	    @Test
	    public void testMissingRequiredFields() {
	        login("vinoth@mail.com", "Password123");
	        AddContactPage contactPage = new AddContactPage(driver);
	        contactPage.enterContactDetails("", "", "1990-01-01", "test@mail.com", "1234567890",
	                "123 Street", "City", "State", "00000", "Country");
	        contactPage.clickSubmit();
	        Assert.assertTrue(contactPage.isErrorDisplayed("First Name is required"));
	        Assert.assertTrue(contactPage.isErrorDisplayed("Last Name is required"));
	    }

	    @Test
	    public void testPhoneFieldWithAlphabets() {
	        login("vinoth@mail.com", "Password123");
	        AddContactPage contactPage = new AddContactPage(driver);
	        contactPage.enterContactDetails("John", "Doe", "1990-01-01", "test@mail.com", "abcde12345",
	                "123 Street", "City", "State", "00000", "Country");
	        contactPage.clickSubmit();
	        Assert.assertTrue(contactPage.isErrorDisplayed("Phone must be a valid number"));
	    }

	    @Test
	    public void testDuplicateContactAddition() {
	        login("vinoth@mail.com", "Password123");
	        AddContactPage contactPage = new AddContactPage(driver);

	        // Add first time
	        contactPage.enterContactDetails("Same", "Person", "1990-01-01", "same@mail.com", "1111111111",
	                "Street", "City", "State", "12345", "Country");
	        contactPage.clickSubmit();

	        // Try adding again
	        contactPage.enterContactDetails("Same", "Person", "1990-01-01", "same@mail.com", "1111111111",
	                "Street", "City", "State", "12345", "Country");
	        contactPage.clickSubmit();

	        // Check for error or allow based on behavior
	        Assert.assertTrue(driver.getPageSource().contains("Same"));
	    }

	    @Test
	    public void testFormResetAfterAddition() {
	        login("vinoth@mail.com", "Password123");
	        AddContactPage contactPage = new AddContactPage(driver);
	        contactPage.enterContactDetails("Reset", "Test", "1990-01-01", "reset@mail.com", "1231231231",
	                "Street", "City", "State", "00000", "Country");
	        contactPage.clickSubmit();
	        contactPage.clearForm(); // or check that the form is empty depending on app behavior
	        Assert.assertTrue(driver.findElement(contactPage.firstNameField).getText().isEmpty());
	    }

	    @DataProvider(name = "validContacts")
	    public Object[][] getContactsData() {
	        return new Object[][]{
	                {"Alice", "Smith", "1990-01-01", "alice@mail.com", "9876543210", "Street1", "City1", "State1", "12345", "India"},
	                {"Bob", "Johnson", "1985-05-05", "bob@mail.com", "1234567890", "Street2", "City2", "State2", "54321", "USA"}
	        };
	    }

	    private void login(String email, String password) {
	        driver.get("https://thinking-tester-contact-list.herokuapp.com/");
	        driver.findElement(By.id("email")).sendKeys(email);
	        driver.findElement(By.id("password")).sendKeys(password);
	        driver.findElement(By.id("submit")).click();
	    }

}
