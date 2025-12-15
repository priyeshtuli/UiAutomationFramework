package MainPagePkg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import java.util.Properties;
import java.io.InputStream;


public class FrameworkConfig {
    private static final Logger log;
    private static final Properties props = new Properties();

    // static block
    static {
        try {
            log = LogManager.getLogger(FrameworkConfig.class);
            log.info("Initializing Framework Config");

            try(InputStream is = FrameworkConfig.class.
                    getClassLoader().
                    getResourceAsStream("testProp.properties")) {
                props.load(is);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // restricts object creation by declaring constructor private
    private FrameworkConfig() {}

    // returns log object
    public static Logger getLogger() {return log;}

    // returns property value
    public static String getProperty(String key) {return  props.getProperty(key);}

    // returns property object
    public static Properties getProperties() {return  props;}

    //set implicit wait
    public static WebDriver setImplicitWait(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
        return driver;
    }

}
