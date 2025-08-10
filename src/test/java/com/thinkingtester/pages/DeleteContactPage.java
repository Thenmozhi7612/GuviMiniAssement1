package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteContactPage {
	
	private WebDriver driver;

    public DeleteContactPage(WebDriver driver) {
        this.driver = driver;
    }

    private By firstDeleteButton = By.xpath("(//button[contains(text(),'Delete')])[1]");
    private By confirmDeleteButton = By.xpath("//button[contains(text(),'Delete') and not(@type)]");

    public void clickFirstDeleteIcon() {
        driver.findElement(firstDeleteButton).click();
    }

    public boolean isConfirmationPopupPresent() {
        return driver.getPageSource().contains("Are you sure you want to delete");
    }

    public void confirmDelete() {
        driver.findElement(confirmDeleteButton).click();
    }

    public boolean isContactDeleted(String name) {
        return !driver.getPageSource().contains(name);
    }

}
