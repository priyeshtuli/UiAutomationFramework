package MainPagePkg;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.*;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class PageClass {

    public WebDriver driver;
    public SupportiveActions supportiveActions;
    // logger
    public static Logger logger;

    //property file reading
    public Properties props;
//    private static File file = new File("C:/Users/Dell/IdeaProjects/untitled/src/test/testProp.properties");
//    private static InputStream reader;
//
  
    public PageClass() {}

    /**
     * Sets up browser and starts it.
     *
     * @param browserName
     * @throws IOException
     */
    public PageClass(String browserName) throws IOException {
        logger = FrameworkConfig.getLogger();
        logger.log(Level.INFO, "Browser requested: " + browserName);

        props = FrameworkConfig.getProperties();

        // if desktop execution is requested. Else remote execution
        if(props.getProperty("remoteExecution").equals("false")) {
            logger.log(Level.INFO, "Regular desktop execution requested against browser: " + browserName);

            switch (browserName) {

                case "chrome":
                    driver = new ChromeDriver();
                    logger.log(Level.INFO, "Browser initiated: " + browserName);
                    break;

                case "firefox":
                    logger.log(Level.INFO, "Browser requested: " + browserName);
                    driver = new FirefoxDriver();
                    break;
            }
        }

        //if(props.getProperty("remoteExecution")=="true") {
        // remote execution over grid
        else {
            logger.log(Level.INFO,"Remoted Execution Requested.");
            System.out.println("Browser requested.");

            ChromeOptions chromeOptions = new ChromeOptions();

        //    chromeOptions.setCapability("browserVersion", "100");
        //    chromeOptions.setCapability("platformName", "Windows");
// Showing a test name instead of the session id in the Grid UI
        //    chromeOptions.setCapability("se:name", "My simple test");
// Other type of metadata can be seen in the Grid UI by clicking on the
// session info or via GraphQL
        //     chromeOptions.setCapability("se:sampleMetadata", "Sample metadata value");

            driver = new RemoteWebDriver(new URL("http://localhost:4444"), chromeOptions);
        }
        driver.manage().window().maximize();

        // makes actions and alert class available
        supportiveActions = new SupportiveActions(driver);
//        this.defaultSettings();
    }

    public PageClass(String browserName,String url) throws IOException {
        this(browserName);
        goToUrl(url);
    }

    public void goToUrl(String url) {
        System.out.println("accessing url:"+ url);
        driver.get(url);
    }

    public String applicationTitleName() {
        return driver.getTitle();
    }

    public String getUrl() {
        return driver.getCurrentUrl();
    }

    public void closeDriver() {
        driver.quit();
    }

    public void takeScreenshot() throws IOException {

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File("./screenshots/" + System.currentTimeMillis() + ".png");
        FileHandler.copy(source, destination);
        System.out.println("Screenshot saved to: " + destination.getAbsolutePath());
    }
}