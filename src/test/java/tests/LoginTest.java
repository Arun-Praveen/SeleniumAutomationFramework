package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {

        LoginPage page = new LoginPage(driver);
        page.enterUserName("admin@yourstore.com");
        page.enterPassword("admin");
        page.clickLogin();
        System.out.println("Title of the page is: " + driver.getTitle());

//        Assert.assertEquals(driver.getTitle(), "nopCommerce demo store. Login");

    }
}
