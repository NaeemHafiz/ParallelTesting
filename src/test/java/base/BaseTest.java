package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {

    // ThreadLocal WebDriver
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Method to get driver
    public static WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod
    public void setup() {

        driver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {

        if (getDriver() != null) {
            getDriver().quit();
            driver.remove(); // very important for memory cleanup
        }
    }
}