import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

// Using the public demo site: https://the-internet.herokuapp.com/login

public class LoginTest {

    WebDriver driver = new ChromeDriver();

    @Test
    void validLoginTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginBtn.click();

        WebElement successMessage = driver.findElement(By.id("flash"));

        assertTrue(successMessage.getText().contains("You logged into a secure area!"));
    }

    @Test
    void invalidLoginTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement errorMessage = driver.findElement(By.id("flash"));

        assertTrue(errorMessage.getText().contains("Your username is invalid!"));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
