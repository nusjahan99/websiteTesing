package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.ElementPage;


public class ElementSectionTest extends BaseClass {


    @BeforeMethod(alwaysRun = true)
        public void runBeforeEachTestMethod(){
            setUp();
            openUrl("https://demoqa.com/");
    }

    @AfterMethod(alwaysRun = true)
        public void closeBrowser(ITestResult testResult){
        tearDown(testResult);
    }

        @Test //( groups = "smoke", description = "This test click element links." )
        public void  clickElementLinkTest() throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.textBoxFunction();
        }

        @Test //(groups = "regression", description = "This test click checkbox links.")
        public void  checkBoxTest () throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.checkBox();
        }

        @Test //(groups = "smoke", description = "This test click radio button links.")
        public void radioButtonTest () throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.radioButton();
        }
//
        @Test
        public void  buttonClicksFunctionTest () throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.buttonClicksFunction();
        }

        @Test
        public void webTableTest () throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.webTable();
        }

        @Test
        public void validateValidAndBrokenLinksTest () throws InterruptedException{
            ElementPage elementPage = new ElementPage(page);
            elementPage.validateValidAndBrokenLinks();
        }



}
