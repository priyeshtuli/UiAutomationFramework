package MainPagePkg;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.net.MalformedURLException;
import java.time.Duration;

/**
 * Provides methods on action class, javascript executor, waits that are readily available for usage.
 */
public class SupportiveActions {

    private Actions actions ;
    private Alert alert;
    private JavascriptExecutor js;
    private WebElement elementInsideShadowDom;
    private WebElement shadowHost;
    private WebElement shadowRoot;
    private WebDriver driver;

    // waits
    public WebDriverWait wait;
    public WebDriverWait fluentWait;
    ExpectedCondition<WebElement> expectedCondition;

    public SupportiveActions(WebDriver driver) throws IOException {
        this.driver= driver;
        actions= new Actions(driver);
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }
    // Implicit Wait
    public WebDriverWait waitImplicitly(int milliSec) {
        wait = new WebDriverWait(this.driver, Duration.ofMillis(milliSec));
        return wait;
    }

    // Explicit Wait
    public void setExplicitWait(int milliSec, int polling_milliSec) {
        fluentWait = (WebDriverWait) new FluentWait<>(driver)
                .withTimeout(Duration.ofMillis(milliSec))
                .pollingEvery(Duration.ofMillis(polling_milliSec));
    }

    // expected condition against element
    public void setExpectedCondition(String condition, WebElement element) {

        switch(condition) {
            case "visibilityOfElementLocated":
                expectedCondition = ExpectedConditions.visibilityOf(element);
                break;
        }
        wait.until(expectedCondition);
    }

    // Fluent Wait
    public void setFluentWait(int milliSec, int polling_milliSec, ExpectedCondition<WebElement> condition) {
        this.setExplicitWait(milliSec, polling_milliSec);
        wait.until(condition);
    }

    public void clickAndHold(WebElement element) {
        actions.clickAndHold(element).perform();
    }

    public void clickAction(WebElement element) {
        actions.click(element).perform();
    }

    public void contextClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public void moveToElement(WebElement element) {
        actions.moveToElement(element).perform();
    }

    private void switchToPopUp() {
        alert = driver.switchTo().alert();
    }

    public void popUpAccept() {
        switchToPopUp();
        alert.accept();
    }

    public void popUpDecline() {
        switchToPopUp();
        alert.dismiss();
    }

    public String popUpGetText(String input) {
        switchToPopUp();
        return alert.getText();
    }

    public void popUpSendKeys(String value) {
        switchToPopUp();
        alert.sendKeys(value);
    }

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public void scrollByPixel(int pixels) {
        js.executeScript("windows.scrollBy(0,pixels)", "");
    }


    // need further resolution on using functions
    public void scrollByPixel(int x_pixel, int y_pixel) {

        js.executeScript("document.querySelector(scroll).scrollLeft=1000");
        js.executeScript("document.querySelector(scroll).scrollTop=1000");
        js.executeScript("windows.scrollBy(x_pixel,y_pixels)");
    }

    public void scrollByPixelHorizontally(int y_pixel) {
        js.executeScript("document.querySelector(scroll).scrollLeft=y_pixel");
    }

    public void clickJS(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public void sendKeysJS(WebElement element, String value) {
        js.executeScript("arguments[0].sendKeys(value);", element);
    }

    public void contextClickJS(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public WebElement goToShadowElementByCSS(WebElement element, String cssSelectorHost, String cssSelectorTarget) {
        // locate element
        elementInsideShadowDom = goToShadowRootByCSS(element, cssSelectorHost);
        return elementInsideShadowDom;
    }

    public WebElement goToShadowRootByCSS(WebElement element, String cssSelectorHost) {
        //locate host
        shadowHost = driver.findElement(By.cssSelector(cssSelectorHost));
        shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
        return shadowRoot;
    }

    public WebElement goToShadow(String cssSelectorShadowHost, String cssSelectorShadowTarget) {
        shadowHost = driver.findElement(By.cssSelector(cssSelectorShadowHost));
        SearchContext shadowRoot = shadowHost.getShadowRoot();

        WebElement innerElement = shadowRoot.findElement(By.cssSelector(cssSelectorShadowTarget));
        return innerElement;
    }

    public void switchToFrame(String xpath) {
        driver.switchTo().frame(driver.findElement(By.xpath(xpath)));
    }
    public void switchOutOfFrame() {
        driver.switchTo().defaultContent();
    }
}