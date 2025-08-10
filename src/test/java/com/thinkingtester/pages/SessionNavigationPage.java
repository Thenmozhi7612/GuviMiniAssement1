package com.thinkingtester.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SessionNavigationPage {
	
	 private WebDriver driver;

	    public SessionNavigationPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    private By logoutButton = By.xpath("//button[text()='Logout']");
	    private By loginButton = By.xpath("//button[text()='Login']");
	    private By contactListHeader = By.xpath("//h1[contains(text(),'Contact List')]");

	    public void clickLogout() {
	        driver.findElement(logoutButton).click();
	    }

	    public boolean isOnLoginPage() {
	        return driver.getCurrentUrl().contains("/login") && driver.findElement(loginButton).isDisplayed();
	    }

	    public boolean isOnContactListPage() {
	        return driver.getCurrentUrl().contains("/contactList") &&
	               driver.findElement(contactListHeader).isDisplayed();
	    }

	    public void goToContactListPageDirectly() {
	        driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");
	    }

}
