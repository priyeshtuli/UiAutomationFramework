package MainPagePkg;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class XpathCollection {

    @FindBy(name="application")
    public static WebElement application;

    @FindBy(className="login")
    public static WebElement login;

    @FindBy(id="username")
    public static WebElement userName;

    @FindBy(id="password")
    public static WebElement password;

    @FindBy(tagName = "btn")
    public static WebElement loginButton;

    @FindBy(className="footer")
    public static WebElement footer;

    @FindBy(id="header")
    public static WebElement header;

    @FindBy(className="paymentValue")
    public static WebElement billValue;

    @FindBy(name="logout")
    public static WebElement logoutButton;

    @FindBy(name="payBtn")
    public static WebElement paymentButton;

    public static final String rowAndCol = "//table[@name=#TABLENAME]//tr[#ROW_NUM]//td[COL_NUM]";

    public String getCellXpath(String tablename, int row, int col) {
        String xpath = rowAndCol.replace("#TABLENAME", tablename);
        xpath = xpath.replace("#ROW_NUM", Integer.toString(row));
        xpath = xpath.replace("#COL_NUM", Integer.toString(col));
        return xpath;
    }

}
