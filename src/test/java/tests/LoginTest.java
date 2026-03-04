package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    String url = "https://the-internet.herokuapp.com/login";

    // 1️⃣ Valid Login
    @Test
    public void validLoginTest() {

        getDriver().get(url);

        getDriver().findElement(By.id("username"))
                .sendKeys("tomsmith");

        getDriver().findElement(By.id("password"))
                .sendKeys("SuperSecretPassword!");

        getDriver().findElement(By.cssSelector("button[type='submit']"))
                .click();

        String message = getDriver()
                .findElement(By.id("flash"))
                .getText();

        Assert.assertTrue(message.contains("You logged into a secure area!"));
    }

    // 2️⃣ Invalid Username
    @Test
    public void invalidUsernameTest() {

        getDriver().get(url);

        getDriver().findElement(By.id("username"))
                .sendKeys("wrongUser");

        getDriver().findElement(By.id("password"))
                .sendKeys("SuperSecretPassword!");

        getDriver().findElement(By.cssSelector("button[type='submit']"))
                .click();

        String message = getDriver()
                .findElement(By.id("flash"))
                .getText();

        Assert.assertTrue(message.contains("Your username is invalid!"));
    }

    // 3️⃣ Invalid Password
    @Test
    public void invalidPasswordTest() {

        getDriver().get(url);

        getDriver().findElement(By.id("username"))
                .sendKeys("tomsmith");

        getDriver().findElement(By.id("password"))
                .sendKeys("wrongPassword");

        getDriver().findElement(By.cssSelector("button[type='submit']"))
                .click();

        String message = getDriver()
                .findElement(By.id("flash"))
                .getText();

        Assert.assertTrue(message.contains("Your password is invalid!"));
    }

    // 4️⃣ Empty Fields
    @Test
    public void emptyFieldsTest() {

        getDriver().get(url);

        getDriver().findElement(By.cssSelector("button[type='submit']"))
                .click();

        String message = getDriver()
                .findElement(By.id("flash"))
                .getText();

        Assert.assertTrue(message.contains("Your username is invalid!"));
    }

    // 5️⃣ Logout Test
    @Test
    public void logoutTest() {

        getDriver().get(url);

        // Login first
        getDriver().findElement(By.id("username"))
                .sendKeys("tomsmith");

        getDriver().findElement(By.id("password"))
                .sendKeys("SuperSecretPassword!");

        getDriver().findElement(By.cssSelector("button[type='submit']"))
                .click();

        // Click logout
        getDriver().findElement(By.cssSelector(".icon-2x.icon-signout"))
                .click();

        String message = getDriver()
                .findElement(By.id("flash"))
                .getText();

        Assert.assertTrue(message.contains("You logged out of the secure area!"));
    }
}