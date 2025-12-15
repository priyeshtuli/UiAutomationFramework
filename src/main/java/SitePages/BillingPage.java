package SitePages;

import MainPagePkg.XpathCollection;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillingPage extends PageFactory {

//    @FindBy(id="header")
//    WebElement header;
//
//    @FindBy(className="paymentValue")
//    WebElement billValue;
//
//    @FindBy(name="logout")
//    WebElement logoutButton;
//
//    @FindBy(name="")
//    WebElement paymentButton;

    public void clickLogout() {
        XpathCollection.logoutButton.click();
    }

    public void clickPayment() {
        XpathCollection.paymentButton.click();
    }

    public String getBillValue() {
        return XpathCollection.billValue.getText();
    }

}
