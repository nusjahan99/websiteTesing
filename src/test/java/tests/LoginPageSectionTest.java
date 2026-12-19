package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.LogInPage;

public class LoginPageSectionTest extends BaseClass {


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
    public void createAccount(){
        LogInPage logInPage = new LogInPage(page);
        logInPage.createAnAcc();

    }

    @Test
    //        (groups ="smoke", description = "This test click element links")
    public void fillTheForm(){
        LogInPage logInPage = new LogInPage(page);
        logInPage.fillTheForm();

    }

    @Test
    //        (groups ="smoke", description = "This test click element links")
    public void dropDown(){
        LogInPage logInPage = new LogInPage(page);
        logInPage.dropDowns();

    }
}
