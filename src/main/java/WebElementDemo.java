
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementDemo {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Find Google search textbox
        WebElement search =
                driver.findElement(By.name("q"));

        // Enter search text
        search.sendKeys("Selenium Automation Testing");

        // Press Enter to search
        search.submit();

        // Close browser
       // driver.quit();
    }
}
//output
// Automatically opens Chrome in searchbar it Ypes like Selenium Automation Testing.