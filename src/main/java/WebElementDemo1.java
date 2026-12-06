
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class WebElementDemo1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://maya.adityauniversity.in/sign-in");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        // Username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("roll_no")
                )
        );

        username.sendKeys("23A91A61D8");

        // Password
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("password")
                )
        );

        password.sendKeys("Venky Arepalli20");

        // Sign In button
        WebElement login = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        );

        System.out.println("Button displayed: " + login.isDisplayed());
        System.out.println("Button enabled: " + login.isEnabled());

        // Scroll to Sign In button
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", login
        );

        // Click
        login.click();

        System.out.println("Sign In button clicked!");

        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Keep browser open for observation
        // driver.quit();
    }
}
// output
// It Automatically Opens the Maya Portal and Sign in with my Credentials.
