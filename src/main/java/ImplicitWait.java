import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Set implicit wait
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // Open application
        driver.get("https://maya.adityauniversity.in/sign-in");

        // Find username
        driver.findElement(By.id("username"))
                .sendKeys("23A91A61D8");

        // Find password
        driver.findElement(By.id("password"))
                .sendKeys("Venky Arepalli@20");

        // Click Login
        driver.findElement(By.id("login"))
                .click();

        driver.quit();
    }
}
// output Will be It Opens Chrome and Sets For 10 seconds for fining Elements
