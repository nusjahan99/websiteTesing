package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DemoQaHomePage extends BaseClass {

    public DemoQaHomePage(Page page) {
        super(page);
    }

    public void siteLogoVisibilityCheck1(){
            Locator toolQA = page.locator("//img[@src='/assets/Toolsqa-DZdwt2ul.jpg']");
            Assert.assertTrue(toolQA.isVisible());
            System.out.println("Visibility of tookQA passed.");
            // Using Assert function, you verify if some value are true, false, both side are equal.
        }

       /* public void getAllThelinks (){
            for ( int i = 0; i <= 8; i++){
                Locator linksOnHomePage = page.locator("//a").nth(i);
                linksOnHomePage.click();
            }

        }


        */

        public void clickOnBannerLink() throws InterruptedException {
            //working newt opened page with the help waitForPopup function
         Locator banner = page.locator("//*[@id=\"root\"]/div/div/div[1]/a");

            Page page2 = page.waitForPopup(() ->{
               banner.click();
            });
            page2.waitForLoadState(); //it wait for page2 to load successfully
            Locator gentleManImage = page.locator("//img[@src='/static/images/svgs/certified.svg']");
            gentleManImage.isVisible();

            //=======================End of the function =======================

            // Print new page information
            System.out.println("New Page URL: " + page2.url());
            System.out.println("New Page Title: " + page2.title());

            Locator textOnThePage = page2.locator("//*[@class='enroll__why--trainer']");
            Assert.assertTrue(textOnThePage.isVisible(),
                    "Trainer element is not visible on the new page");
        }



    public void checkLinks (){
            Locator links = page.getByText("Elements");
            links.click();
        }





        @Test
        public void runner () throws InterruptedException{
            setUp();
            openUrl("https://demoqa.com/");
            siteLogoVisibilityCheck1();
            clickOnBannerLink();
          //  getAllThelinks();
            checkLinks();

        }



}
