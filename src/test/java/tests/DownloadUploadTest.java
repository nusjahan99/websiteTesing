package tests;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.DownloadUploadPage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DownloadUploadTest extends BaseClass {

        private static final Path UPLOAD_FILE = Paths.get("src", "test", "resources", "testdata", "sample-upload.txt");

        @BeforeMethod(alwaysRun = true)
        public void runBeforeEachTestMethod(){
            setUp();
            openUrl("https://demoqa.com/");
        }

        @AfterMethod(alwaysRun = true)
        public void closeBrowser(ITestResult testResult) {
            tearDown(testResult);
        }


        @Test
        public void validateDownloadButtonTest (){
            Assert.assertTrue(Files.exists(UPLOAD_FILE), "Test file is missing: " + UPLOAD_FILE);

            DownloadUploadPage uploadPage = new DownloadUploadPage(page);
            uploadPage.openUploadAndDownloadPage();

            uploadPage.uploadFile(UPLOAD_FILE);
            uploadPage.verifyUploadedFileName(UPLOAD_FILE.getFileName().toString());
        }


        @Test (groups = {"smoke", "regression"}, description = "Download the sample file and check it was saved")
        public void validateUploadFileTest () throws Exception {
            DownloadUploadPage uploadPage = new DownloadUploadPage(page);
            uploadPage.openUploadAndDownloadPage();

            Path downloadedFile = uploadPage.downloadFile();

            // The file must exist on disk and must not be empty
            Assert.assertTrue(Files.exists(downloadedFile), "Downloaded file was not saved");
            Assert.assertTrue(Files.size(downloadedFile) > 0, "Downloaded file is empty");
            Assert.assertEquals(downloadedFile.getFileName().toString(), "Homework2.2.docx");
        }





}
