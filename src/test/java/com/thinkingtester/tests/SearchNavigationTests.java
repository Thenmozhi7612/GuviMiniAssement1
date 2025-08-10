package com.thinkingtester.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.thinkingtester.pages.LoginPage;
import com.thinkingtester.pages.SessionNavigationPage;
import com.thinkingtester.utils.BaseTest;

public class SearchNavigationTests extends BaseTest {
	
	SessionNavigationPage sessionPage;

    @BeforeMethod
    public void setup() {
        driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
        new LoginPage(driver).login("yourEmail@example.com", "yourPassword");
        sessionPage = new SessionNavigationPage(driver);
    }

    @Test
    public void testLogoutRedirectsToLogin() {
        sessionPage.clickLogout();
        Assert.assertTrue(sessionPage.isOnLoginPage(), "Logout did not redirect to login page.");
    }

    @Test
    public void testLoginStateAfterRefresh() {
        driver.navigate().refresh();
        Assert.assertTrue(sessionPage.isOnContactListPage(), "User is not retained on refresh.");
    }

    @Test
    public void testAccessContactListWithoutLogin() {
        sessionPage.clickLogout();
        sessionPage.goToContactListPageDirectly();
        Assert.assertTrue(sessionPage.isOnLoginPage(), "Unauthenticated access to contact list should be redirected.");
    }

    @Test
    public void testBackAfterLogoutShouldNotShowContactList() {
        sessionPage.clickLogout();
        driver.navigate().back();
        Assert.assertTrue(sessionPage.isOnLoginPage(), "User accessed contact list after logout via back button.");
    }

}
