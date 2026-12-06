
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Scanner;

public class WebElementMaya {

    public static void main(String[] args) {

        // 1. Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // 2. Maximize browser
        driver.manage().window().maximize();

        // 3. Open MyMaya portal
        driver.get("https://maya.adityauniversity.in/sign-in");

        // 4. Create Explicit Wait
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        // 5. Find Username textbox
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("roll_no")
                )
        );

        // 6. Enter Roll Number
        username.sendKeys("23A91A61D8");

        // 7. Find Password textbox
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("password")
                )
        );

        // 8. Enter Password
        password.sendKeys("Venky Arepalli20");

        // 9. Find Sign In button
        WebElement login = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        );

        // 10. Click Sign In
        login.click();

        System.out.println("Sign In button clicked!");

        // 11. Keep browser open to observe result
        System.out.println("Press Enter in console to close browser.");

        Scanner sc = new Scanner(System.in);
        sc.nextLine();

        // 12. Close browser
        driver.quit();
    }
}
