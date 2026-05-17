import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import static org.testng.Assert.assertTrue;

public class FileDownloadTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
        chromePrefs.put("profile.default_content_settings.popups ", 0);
        chromePrefs.put("download.default_directory", System.getProperty("C:\\Users\\VsL\\Downloads"));
        options.setExperimentalOption("prefs", chromePrefs);
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkFileDownload() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/download");
        List<WebElement> list = driver.findElements(By.cssSelector(".example a"));
        WebElement el = list.get(list.size() - 1);
        String expectedFileName = el.getText();
        el.click();
        Thread.sleep(5000);
        String downloadPath = System.getProperty("user.home") + "\\Downloads";
        File folder = new File(downloadPath);
        File[] listOfFiles = folder.listFiles();
        boolean found = false;
        if (listOfFiles != null) {
            for (File file : listOfFiles) {
                if (file.isFile()) {
                    System.out.println(file.getName());
                    if (file.getName().equals(expectedFileName)) {
                        found = true;
                        file.deleteOnExit();
                        break;
                    }
                }
            }
        }
        assertTrue(found, "Downloaded document is not found");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
