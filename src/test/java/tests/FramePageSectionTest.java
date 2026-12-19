package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.FramePage;

public class FramePageSectionTest extends BaseClass {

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
        public void clickElementLinkTest(){
            FramePage framePage = new FramePage(page);
            framePage.frameValidation();

    }
}
