import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CheckboxesTest {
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
    public void checkCheckboxes() {
        SoftAssert softAssert = new SoftAssert();
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement firstCheckbox = driver.findElements(By.cssSelector("input[type=checkbox]")).get(0);
        softAssert.assertFalse(firstCheckbox.isSelected(), "First checkbox should be unchecked");
        firstCheckbox.click();
        softAssert.assertTrue(firstCheckbox.isSelected(), "First checkbox should be checked");
        WebElement secondCheckbox = driver.findElements(By.cssSelector("input[type=checkbox]")).get(1);
        softAssert.assertTrue(secondCheckbox.isSelected(),"Second checkbox should be checked");
        secondCheckbox.click();
        softAssert.assertFalse(secondCheckbox.isSelected(),"Second checkbox should be unchecked");
        softAssert.assertAll();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}