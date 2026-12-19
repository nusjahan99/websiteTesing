package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormPage extends BaseClass {

    public FormPage(Page page) {
        super(page);
    }

    public void clickFormsButton (){
            Locator formsLink = page.getByText("Forms");
            formsLink.click();

            page.title();
            System.out.println(page.title());
            Assert.assertEquals(page.title(), "demosite");

            Locator practiceForm = page.locator("//span[@class='text']").nth(9);
            //   (//span[@class='text'])[9]
            practiceForm.click();
    }

        public void helperFunction_FillTheForm(String locatorValue, String dataValue ){
            page.getByPlaceholder(locatorValue).fill(dataValue);
        }


        public void studentFormRegistration (){

            helperFunction_FillTheForm("First Name","Purple");
            helperFunction_FillTheForm("Last Name","Pancake");
            helperFunction_FillTheForm("name@example.com","amazingKiwi@gmail.com");

            page.locator("//label[@for='gender-radio-1']").check();
            page.locator("//label[@for='gender-radio-2']").check();
            page.locator("//label[@for='gender-radio-3']").check();
            helperFunction_FillTheForm("Mobile Number", "987654321");

            page.locator("//input[@Class='subjects-auto-complete__input']").fill("QA");
           // xpathLocator("//input[@Class='subjects-auto-complete__input']","QA");

            page.locator("//input[@id='hobbies-checkbox-1']").check();
            page.locator("//input[@id='hobbies-checkbox-2']").check();
            page.locator("//input[@id='hobbies-checkbox-3']").check();
            helperFunction_FillTheForm("Current Address","123 PersimmonTree Street");

        }




    @Test
    public void executeYourCode(){
        setUp();
        openUrl("https://demoqa.com/");
        clickFormsButton();
        studentFormRegistration();

    }
}
