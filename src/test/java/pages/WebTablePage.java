package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WebTablePage extends BaseClass {


    public WebTablePage(Page page) {
        super(page);
    }

    public void webTable() {
        Locator webPath = page.locator("//ul[@class='menu-list']/child::li").nth(3);
        webPath.click();

        page.getByText("First Name").isVisible();
        page.getByText("Last Name").isVisible();
        page.getByText("name@example.com").isVisible();
        page.getByText("Age").isVisible();
        page.getByText("Salary").isVisible();
        page.getByText("Department").isVisible();
        page.getByText("Action").isVisible();


    }

    //the new record is added to the table
        public void addRecord() {
            Locator addButton = page.locator("#addnewRecordbutton");
            addButton.click();
            Locator firstNameField = page.locator("//input[@id='firstName']");
            firstNameField.fill("Rose");
    }

    //    public void addARecord(){
//        Locator addButton = page.locator("#addNewRecordButton");
//        addButton.click();
//
//        Locator firsNameField = page.locator("//input[@id='firstName']");
//        firsNameField.fill("John");
////Student will complete that
//    }

    public void validateNewRecord() {
        Locator firstname = page.locator("//td[text()='Rose'] ");
        String fName = firstname.textContent();
        Assert.assertTrue(fName.contains("Rose"));

        Locator lastname = page.locator("//td[text()='Mary']");
        String lName = lastname.textContent();
        Assert.assertTrue(lName.contains("Mary"));

    }

    public void validateLinks() throws InterruptedException {
        Locator homeLink = page.locator("simpleLink");
        Page page2 = page.waitForPopup(() -> {
            homeLink.click();
        });
//
//        page2.waitForLoadState();  //it waits for page2 load successfully
//        Locator elementLink = page.getByText("Elements");
//        elementLink.isVisible();

    }

        public void validateValidAndBrokenLinks () throws InterruptedException {

            //valid link: takes you to expected page
            //invalid link: take you to an unexpected page.
            Locator brokenLinkSection = page.locator("//ul[@class='menu-list']/ child::li").nth(6);
            brokenLinkSection.click();

            Locator validLink = page.getByText("Click Here for Valid Link");
            validLink.click();
            Thread.sleep(3000);

            // how the link looks like
            String linkText = validLink.getAttribute("href");
            System.out.println("Url: " + linkText);

            //Test an invalid link
            Locator inValidLink = page.locator("(//h1[@class ='text-center']/following-sibling::a)[2]");

            inValidLink.click();

            Locator brokenLinkVisibleText = page.locator("#example");
            Assert.assertTrue(brokenLinkVisibleText.isVisible());


//            Assert.assertFalse(elementLink.isVisible());
//            Thread.sleep(3000);

        }

//
//        @Test
//        public void executeYourCode () {
//            setUp();
//            openUrl("https://demoqa.com/");
//            clickElementButton();
//
//
//        }

}
