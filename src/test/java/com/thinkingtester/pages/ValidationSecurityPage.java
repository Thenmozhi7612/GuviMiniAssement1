package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ValidationSecurityPage {
	
	private WebDriver driver;

    public ValidationSecurityPage(WebDriver driver) {
        this.driver = driver;
    }

    private By addContactButton = By.xpath("//button[contains(text(),'Add Contact')]");
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By addressField = By.id("street1"); // Adjust if different
    private By submitButton = By.xpath("//button[text()='Submit']");
    private By errorText = By.xpath("//*[contains(text(),'required') or contains(text(),'limit')]");

    public void openAddContactForm() {
        driver.findElement(addContactButton).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lname);
    }

    public void enterAddress(String address) {
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
    }

    public String getFirstNameFieldValue() {
        return driver.findElement(firstNameField).getAttribute("value");
    }

    public boolean isErrorDisplayed() {
        return driver.findElements(errorText).size() > 0;
    }

    public String getAddressValue() {
        return driver.findElement(addressField).getAttribute("value");
    }


}
