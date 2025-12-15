package SitePages;

import MainPagePkg.PageClass;
import MainPagePkg.XpathCollection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.IOException;

public class LoginPage extends PageClass {

    private String usernameTxt="";
    private String passwordTxt="";

    public LoginPage() throws IOException {
    }

    @FindBy(id="username")
    WebElement userName;

    @FindBy(id="password")
    WebElement password;

    @FindBy(tagName = "btn")
    WebElement loginButton;

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public void enterUsername(String username) {
        this.usernameTxt=username;
        XpathCollection.userName.sendKeys(username);
    }

    public void enterPassword(String password) {
        this.passwordTxt=password;
        XpathCollection.password.sendKeys(password);
    }

    public void clickLoginButton() {
        XpathCollection.loginButton.click();
    }

    public String getUsername() {
        return usernameTxt;
    }

    public String getPassword() {
        return passwordTxt;
    }


}
