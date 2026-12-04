
package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Pages.LoginPage;

public class LoginTest {

    public static void main(String[] args) {

        // Launch Edge browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://maya.adityauniversity.in/");

        // Click Login link
        driver.findElement(By.linkText("Login")).click();

        // Scroll down
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,200)");

        // Create LoginPage object
        LoginPage lp = new LoginPage(driver);

        // Enter your credentials
        String user_name = "23A91A61D8";
        String pass_word = "Venky Arepalli20";

        // Call LoginPage methods
        lp.username(user_name);
        lp.password(pass_word);
        lp.login();

        // Close browser after execution
        // Uncomment when you finish testing
        // driver.quit();
    }
}
