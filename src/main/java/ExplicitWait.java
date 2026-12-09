import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ExplicitWait {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://maya.adityauniversity.in/sign-in");

        // Create Explicit Wait
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until username field is visible
        WebElement username =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("username")
                        )
                );

        // Enter username
        username.sendKeys("23A91A61D8");

        // Wait until password field is visible
        WebElement password =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("password")
                        )
                );

        password.sendKeys("Venky Arepalli20");

        // Wait until Login button is clickable
        WebElement login =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("login")
                        )
                );

        login.click();

        driver.quit();
    }
}
//1. Chrome opens the application.
//2. Selenium creates a 10-second explicit wait.
//3. Selenium waits until the username field is visible.
//4. It enters the username.
//5. Selenium waits until the password field is visible.
//6. It enters the password.
//7. Selenium waits until the Login button is clickable.
//8. It clicks the button.