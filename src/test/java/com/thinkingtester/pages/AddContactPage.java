package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddContactPage {
	
	private WebDriver driver;

    public By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By birthdateField = By.id("birthdate");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By streetField = By.id("street1");
    private By cityField = By.id("city");
    private By stateField = By.id("stateProvince");
    private By zipField = By.id("postalCode");
    private By countryField = By.id("country");
    private By submitButton = By.xpath("//button[text()='Submit']");

    private By errorMessages = By.className("error");

    public AddContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterContactDetails(String firstName, String lastName, String birthdate,
                                     String email, String phone, String street, String city,
                                     String state, String zip, String country) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(birthdateField).sendKeys(birthdate);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(streetField).sendKeys(street);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(zipField).sendKeys(zip);
        driver.findElement(countryField).sendKeys(country);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public boolean isErrorDisplayed(String expectedText) {
        return driver.findElements(errorMessages).stream()
                .anyMatch(e -> e.getText().contains(expectedText));
    }

    public void clearForm() {
        driver.findElement(firstNameField).clear();
        driver.findElement(lastNameField).clear();
        driver.findElement(birthdateField).clear();
        driver.findElement(emailField).clear();
        driver.findElement(phoneField).clear();
        driver.findElement(streetField).clear();
        driver.findElement(cityField).clear();
        driver.findElement(stateField).clear();
        driver.findElement(zipField).clear();
        driver.findElement(countryField).clear();
    }

}
