import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class HoverTests {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkHovers() {
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
        List<WebElement> profiles = driver.findElements(By.className("figure"));
        for (int i = 0; i < profiles.size(); i++) {
            profiles = driver.findElements(By.className("figure"));
            WebElement profile = profiles.get(i);
            actions.moveToElement(profile).perform();
            WebElement title = profile.findElement(By.tagName("h5"));
            WebElement link = profile.findElement(By.tagName("a"));
            link.click();
            String pageError = driver.getPageSource();
            Assert.assertFalse(pageError.contains("404"));
            driver.navigate().back();
        }
    }

            @AfterMethod
            public void tearDown() {
                if (driver != null) {
                    driver.quit();
                }
            }
        }
