package testClasses;

import MainPagePkg.PageClass;
import SitePages.BillingPage;
import SitePages.LandingPage;
import SitePages.LoginPage;
import SitePages.LogoutPage;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.MalformedURLException;

public class TestClass {
    PageClass page;
    LandingPage landing;
    LoginPage login;
    LogoutPage logout;
    BillingPage billing;

    String url="https://www.zscaler.com/";

    public TestClass() {
        System.out.println(" Test Class");
    }

    @BeforeTest
    public void beforeTest() throws IOException {
        page = new PageClass("chrome");
        landing = new LandingPage();
 /*       login = new LoginPage();
        logout = new LogoutPage();
        billing = new BillingPage();
 */   }

    @Test
    public void testNew() {

        System.out.println("starting test..");
        landing.goToUrl(this.url);
//      Assert.assertEquals(landing.getUrl(), url);
        landing.goToLoginPage();
        System.out.println(".....................................");
        login.enterUsername("admin");
        login.enterPassword("admin");
        login.clickLoginButton();
        Assert.assertEquals( login.applicationTitleName(), " some test i did");

    }

    @AfterTest
    public void afterTest() {
        page.closeDriver();
    }
}
