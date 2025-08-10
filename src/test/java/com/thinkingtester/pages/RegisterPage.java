package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

	
	private WebDriver driver;

    private By signUpLink = By.linkText("Register");
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By confirmPasswordField = By.id("confirmPassword");
    private By submitButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.className("error-message"); // Update if site uses a different class

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openRegisterForm() {
        driver.findElement(signUpLink).click();
    }

    public void register(String firstName, String lastName, String email, String password, String confirmPassword) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
        driver.findElement(submitButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("login");
    }
}
