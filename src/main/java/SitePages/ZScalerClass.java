package SitePages;

import MainPagePkg.PageClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZScalerClass {

    WebDriver driver;
    String url = "https://www.zscaler.com/";


    public ZScalerClass(String browserName) {
//        super(browserName);
        driver = new ChromeDriver();
        driver.get(url);
    }

    public void goToWhyZscaler() {

        WebElement button = driver.findElement(By.linkText("Platform"));
        button.click();
        WebElement whyZs = driver.findElement(By.linkText("Why Zscaler"));
        whyZs.click();
    }
/*
    public String getText() {
//        driver.findElement(By.)
    }*/
}
