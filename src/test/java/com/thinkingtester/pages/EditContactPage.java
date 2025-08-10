package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditContactPage {
	
	private WebDriver driver;

    private By editButton = By.xpath("//button[text()='Edit']");
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By submitButton = By.xpath("//button[text()='Save']");
    private By cancelButton = By.xpath("//button[text()='Cancel']");
    private By errorMessage = By.className("error");

    public EditContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickEditButton() {
        driver.findElement(editButton).click();
    }

    public void updateEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void updatePhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clearLastName() {
        driver.findElement(lastNameField).clear();
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    public boolean isValidationErrorDisplayed(String expectedText) {
        return driver.findElement(errorMessage).getText().contains(expectedText);
    }

    public String getEmailValue() {
        return driver.findElement(emailField).getAttribute("value");
    }

    public String getPhoneValue() {
        return driver.findElement(phoneField).getAttribute("value");
    }

}
