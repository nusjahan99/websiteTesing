package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ElementPage extends BaseClass {

        private final String ELEMENTS_LINK = "Elements";
        private final String TEXT_BOX = "//ul[@class='menu-list']/child::li";
       // private final String elements = "Elements";
        //private final String elements = "Elements";
        
        
        public ElementPage(Page page) {
                super(page);
        }


        public void clickElementButton (){
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();
                
                page.title();
                System.out.println(page.title());
                Assert.assertEquals(page.title(), "demosite");

        }
        
        public void textBoxFunction()  {

                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();
                //Printing the page title
                page.title();
                System.out.println(page.title());

                //To Validate by Assertion that we are on the right page
                Assert.assertEquals(page.title(), "demosite");

                Locator locator_textBox = page.locator(TEXT_BOX).nth(0);
                locator_textBox.click();

                // fill the form
                helperFunction_FillTheForm1("Full Name", "Purple Pancake");
                helperFunction_FillTheForm1("name@example.com", "pPancake@gmail.com");
                helperFunction_FillTheForm1("Current Address", "123 main st");

                page.locator("#permanentAddress").fill("123 main st, NewYork");
                Locator submitButton = page.locator("#submit");
                submitButton.isVisible();
                submitButton.click();

        }


        public void checkBox() {
                // clicking on element page
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();

                Locator checkBox = page.locator("//ul[@class='menu-list']/child::li").nth(1);
                checkBox.click();
                Locator checkBox2 = page.locator("[role=checkbox]");

        //Make sure the checkBox is not checked initially
                Boolean bol = checkBox2.isChecked();
                Assert.assertFalse(bol);

        //Make sure the checkBox is checked after clicking
                checkBox2.click();
                Assert.assertTrue(checkBox2.isChecked());

        //Assertion for visible text
                page.getByText("You have selected :").isVisible();
                page.getByText("home", new Page.GetByTextOptions().setExact(true)).isVisible();
                page.getByText("desktop", new Page.GetByTextOptions().setExact(true)).isVisible();

        }

        public void helperFunction_FillTheForm1(String locatorValue, String dataValue ){
                page.getByPlaceholder(locatorValue).fill(dataValue);
        }

        public void buttonClicksFunction(){
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();

                Locator button = page.locator("//ul[@class='menu-list']/child::li").nth(4);
                button.click();

                Locator doubleClick = page.locator("#doubleClickBtn");
                doubleClick.dblclick();
                System.out.println("You have double clicked the button.");

                Locator rightClick = page.locator("#rightClickBtn");
                rightClick.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
                System.out.println("You have right clicked the button.");

                // "//tagName[@element'value']"
                Locator dynamicClick = page.locator("//button[@class='btn btn-primary']").nth(2);
                //dynamicClick.click(new Locator.ClickOptions().setButton(MouseButton.MIDDLE));
                dynamicClick.click();
                System.out.println("You have clicked on the dynamic button.");

        }

        public void radioButton(){
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();

                Locator radiobutton = page.locator("//ul[@class='menu-list']/child::li").nth(2);
                radiobutton.click();

                Locator yesButton =page.getByLabel("Yes");
                yesButton.click();
                Assert.assertTrue(yesButton.isChecked());
                // The expected string appear
                Locator yesText = page.locator("//span[@class='text-success']");
                Assert.assertTrue(yesText.isVisible());

                Locator impressiveButton = page.getByLabel("Impressive");
                impressiveButton.click();
                Assert.assertTrue(impressiveButton.isChecked());

                page.getByText("You have selected :").isVisible();


        }



        public void webTable(){
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();

                Locator webTableSection = page.locator("//ul[@class='menu-list']/ child::li").nth(3);
                webTableSection.click();

                page.getByText("First Name").isVisible();
                page.getByText("Last Name").isVisible();
                page.getByText("Age").isVisible();

                page.getByText("Email").isVisible();
                page.getByText("Salary").isVisible();
                page.getByText("Department").isVisible();
                page.getByText("Action").isVisible();

        }

        public void addARecord(){
                Locator addButton = page.locator("#addNewRecordButton");
                addButton.click();

                Locator firsNameField = page.locator("//input[@id='firstName']");
                firsNameField.fill("Rose");
                //Student will complete that
        }

        //    the record is added to the table
        public void validateNewRecord(){
                Locator firstName = page.locator("//td[text()='Rose']");
                String fName= firstName.textContent();
                Assert.assertTrue(fName.contains("Rose"));

                Locator lastName = page.locator("//td[text()='Mary']");
                String lName= lastName.textContent();
                Assert.assertTrue(lName.contains("Mary"));

        }

        public void validateLinks(){
                Locator homeLink = page.locator("simpleLink");
                System.out.println("The way link text looks: "+homeLink.textContent());
                Page page2 = page.waitForPopup(() ->{
                        homeLink.click();
                });

                page2.waitForLoadState();// it waits for page2 load successfully
                Locator elementLink = page.getByText("Elements");
                elementLink.isVisible();
        }

        public void validateValidAndBrokenLinks() throws InterruptedException {
                //valid link: takes you to expected page
                //invalid link: take you to an unexpected page.
                Locator elementLink = page.getByText(ELEMENTS_LINK);
                elementLink.click();

                Locator brokenLinkSection = page.locator("//ul[@class='menu-list']/ child::li").nth(6);
                brokenLinkSection.click();

                Locator validLink = page.getByText("Click Here for Valid Link");
                validLink.click();
                elementLink.isVisible();
                Thread.sleep(3000);
        // how the link looks like
                String linkText = validLink.getAttribute("href");
                System.out.println("Url: " + linkText);

                //Test an invalid link
                Locator invalidLink = page.locator("//h1[@class='text-center']/following-sibling::a").nth(1);
                String broLinkText = invalidLink.getAttribute("href");
                System.out.println("Broken link: " + broLinkText);
                invalidLink.click();

//        Locator brokeLinkVisibleText = page.locator("//div[@id= 'content']/child::div/child::h3");
//        assertTrue(brokeLinkVisibleText.isVisible(), "1st assertion failed");

//        assertFalse(elementLink.isVisible(), "2nd assertion failed");
//        Thread.sleep(3000);

        }

        @Test
        public void runner () throws InterruptedException{

                setUp();
                openUrl("https://demoqa.com/");
                textBoxFunction();
                //checkBoxTest();
                buttonClicksFunction();
                radioButton();
                webTable();
                validateValidAndBrokenLinks();

        }

















}
