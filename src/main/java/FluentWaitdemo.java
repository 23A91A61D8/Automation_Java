import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitdemo {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://maya.adityauniversity.in/sign-in");

        // Create Fluent Wait
        FluentWait<WebDriver> wait =
                new FluentWait<>(driver)

                        // Maximum waiting time
                        .withTimeout(Duration.ofSeconds(15))

                        // Check every 2 seconds
                        .pollingEvery(Duration.ofSeconds(2))

                        // Ignore NoSuchElementException
                        .ignoring(NoSuchElementException.class);

        // Wait for username field
        WebElement username =
                wait.until(d -> d.findElement(By.id("username")));

        // Enter username
        username.sendKeys("23A91A61D8");

        driver.quit();
    }
}
// Chrome browser opens.

//Sign-in page opens.

//Fluent Wait starts checking for id="username".

//Selenium checks every 2 seconds.

//Username field is found.

//Selenium enters 23A91A61D8.

//Chrome browser closes.