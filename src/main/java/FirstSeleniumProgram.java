
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumProgram {

    public static void main(String[] args) {

        // Step 1: Create Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Step 2: Open Google website
        driver.get("https://www.google.com");

        // Step 3: Get website title
        String title = driver.getTitle();

        // Step 4: Print website title
        System.out.println("Page Title: " + title);

        // Step 5: Get current URL
        String url = driver.getCurrentUrl();

        // Step 6: Print current URL
        System.out.println("Current URL: " + url);

        // Step 7: Close browser session
        driver.quit();
    }
}
// output
// It opens the Google Browser and Quits the Browser
//Page Title: Google
//Current URL: https://www.google.com/