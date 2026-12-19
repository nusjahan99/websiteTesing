package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.DemoQaHomePage;

public class DemoQaHomeSectionTest extends BaseClass {

    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://demoqa.com/");

    }

    @AfterMethod
    public void closeBrowser(ITestResult result){
        tearDown(result);
    }


    @Test
    //        (groups ="smoke", description = "This test click element links")
    public void siteLogoVisibility(){
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.siteLogoVisibilityCheck1();

    }

    @Test
    //        (groups ="smoke", description = "This test click element links")
    public void clickOnBanner() throws InterruptedException {
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.clickOnBannerLink();

    }

    @Test
    //        (groups ="smoke", description = "This test click element links")
    public void checkLink() {
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.checkLinks();

    }


}
