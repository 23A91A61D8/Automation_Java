
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class google {

    public static void main(String[] args) {

        // Create Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");
        driver.findElement(By.id("ti6dpd")).sendKeys("President of India");


        // Get and print the page title
        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        // Close the browser
        driver.quit();
    }
}
