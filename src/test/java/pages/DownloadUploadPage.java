package pages;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Path;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DownloadUploadPage extends BaseClass {

//
//        private final Locator elementTile = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Elements"));
//        private final Locator uploadAndDownloadSection = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Upload and Download"));
//        private final Locator downloadButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Download"));
//        private final Locator chooseFile = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File"));
//
//
//        public void clickOnElementTile(){
//            elementTile.click();
//        }
//
//        public void clickOnUploadAndDownloadSection (){
//            uploadAndDownloadSection.click();
//        }
//
//        public void downloadFile() {
//            Download download = page.waitForDownload(() -> {
//                downloadButton.click();
//            });
//        }
//
//        public void uploadFile(){
//            chooseFile.setInputFiles(Paths.get("Homework2.2.docx"));
//        }



    // LOCATORS (private: only this class can see them)
    // =====================================================================
    private static final String ELEMENTS_TEXT = "Elements";
    private static final String UPLOAD_DOWNLOAD_MENU = "Upload and Download";
    private static final String DOWNLOAD_BUTTON = "#downloadButton";
    private static final String UPLOAD_INPUT = "#uploadFile";
    private static final String UPLOADED_FILE_PATH = "#uploadedFilePath";

    // Downloaded files are saved in this folder (inside the project)
    private static final String DOWNLOAD_FOLDER = "downloads";

    public DownloadUploadPage(Page page) {
        super(page);
    }

    // =====================================================================
    // PUBLIC page actions
    // =====================================================================

    public void openUploadAndDownloadPage() {
        log.info("Opening Elements > Upload and Download");
        page.getByText(ELEMENTS_TEXT).click();
        page.getByText(UPLOAD_DOWNLOAD_MENU, new Page.GetByTextOptions().setExact(true)).click();

        // Make sure we are on the right page before we continue
        assertThat(page.locator(DOWNLOAD_BUTTON)).isVisible();
    }

    /*
     * Clicks "Download" and saves the file in the downloads folder.
     * Returns the path of the saved file, so the test can check it.
     */
    public Path downloadFile() {
        // waitForDownload: start waiting, THEN click, then give us the download
        Download download = page.waitForDownload(() -> {
            page.locator(DOWNLOAD_BUTTON).click();
        });

        String fileName = download.suggestedFilename();
        Path savedFile = Paths.get(DOWNLOAD_FOLDER, fileName);
        download.saveAs(savedFile);

        log.info("Downloaded file saved to: " + savedFile);
        return savedFile;
    }

    // Chooses a file from the computer in the "Choose File" input
    public void uploadFile(Path file) {
        log.info("Uploading file: " + file);
        page.locator(UPLOAD_INPUT).setInputFiles(file);
    }

    // After uploading, the page shows the file name, e.g. C:\fakepath\sample-upload.txt
    public void verifyUploadedFileName(String fileName) {
        assertThat(page.locator(UPLOADED_FILE_PATH)).containsText(fileName);
        log.info("Page shows uploaded file: " + fileName);
    }

















} //class ends here
