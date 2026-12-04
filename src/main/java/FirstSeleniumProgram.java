
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumProgram {

    public static void main(String[] args) {

        // Create Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Print website title
        System.out.println(driver.getTitle());

        // Close the browser
        driver.quit();
    }
}
// output will be it automatically opens the google browser and wuits the browser
