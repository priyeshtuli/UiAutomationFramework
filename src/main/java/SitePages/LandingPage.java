package SitePages;

import MainPagePkg.PageClass;
import MainPagePkg.XpathCollection;
import org.apache.logging.log4j.Level;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;




/**
 *
 */
public class LandingPage extends PageClass {

    XpathCollection xpath;

    public LandingPage() {
        super();
        logger.log(Level.INFO,"LANDING PAGE CREATED...");
    }

        @FindBy(name="application")
        WebElement application;

    @FindBy(className="login")
    WebElement login;

    public void goToLoginPage() {
        System.out.println("Login page...");
        login.click();
//        XpathCollection.login.click();
    }

}
