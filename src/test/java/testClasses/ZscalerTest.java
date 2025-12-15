package testClasses;

import SitePages.ZScalerClass;
import org.testng.annotations.Test;

public class ZscalerTest {

    ZScalerClass  zScalerClass;

    @Test
    public void test() {
        zScalerClass = new ZScalerClass("chrome");
        zScalerClass.goToWhyZscaler();
    }

}
