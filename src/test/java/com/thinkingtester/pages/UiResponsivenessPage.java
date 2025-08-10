package com.thinkingtester.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UiResponsivenessPage {
	
	private WebDriver driver;

    public UiResponsivenessPage(WebDriver driver) {
        this.driver = driver;
    }

    private By addContactButton = By.xpath("//button[contains(text(),'Add Contact')]");
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By submitButton = By.xpath("//button[text()='Submit']");
    private By successToast = By.xpath("//*[contains(text(),'Contact')]"); // Adjust based on actual text

    public void openAddContactForm() {
        driver.findElement(addContactButton).click();
    }

    public boolean areFieldsAligned() {
        // Check alignment based on x/y location (basic pixel comparison)
        int x1 = driver.findElement(firstNameField).getLocation().getX();
        int x2 = driver.findElement(lastNameField).getLocation().getX();
        int x3 = driver.findElement(emailField).getLocation().getX();
        int x4 = driver.findElement(phoneField).getLocation().getX();
        int x5 = driver.findElement(submitButton).getLocation().getX();

        return x1 == x2 && x2 == x3 && x3 == x4 && Math.abs(x4 - x5) <= 20;
    }

    public void addDummyContact() {
        driver.findElement(firstNameField).sendKeys("UI");
        driver.findElement(lastNameField).sendKeys("Test");
        driver.findElement(emailField).sendKeys("ui@test.com");
        driver.findElement(phoneField).sendKeys("1234567890");
        driver.findElement(submitButton).click();
    }

    public boolean isSuccessToastVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
            return toast.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

}
