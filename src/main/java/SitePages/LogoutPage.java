package SitePages;

import MainPagePkg.PageClass;
import MainPagePkg.XpathCollection;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class LogoutPage extends PageClass {

//    @FindBy(className="footer")
//    WebElement footer;

    String footerTxt="";

    public LogoutPage() throws IOException {
    }

    public String getFooterValue(By by, String value) {

        switch(by.toString()) {
            case "className":
                footerTxt= XpathCollection.footer.findElement(By.className(value)).getText();
                break;

                case "xpath":
                    footerTxt= XpathCollection.footer.findElement(By.xpath(value)).getText();
                    break;

                    case "id":
                    footerTxt= XpathCollection.footer.findElement(By.id(value)).getText();
                    break;

                    case  "name":
                    footerTxt= XpathCollection.footer.findElement(By.name(value)).getText();
                    break;

            default:
                footerTxt= null;
        }
        return footerTxt;
    }
}
