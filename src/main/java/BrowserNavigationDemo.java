import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigationDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // 1. Open Google
        driver.get("https://www.google.com");

        System.out.println("Page 1: " + driver.getTitle());

        // 2. Navigate to Amazon
        driver.navigate().to("https://www.amazon.in");

        System.out.println("Page 2: " + driver.getTitle());

        // 3. Go back
        driver.navigate().back();

        System.out.println("After Back: " + driver.getTitle());

        // 4. Go forward
        driver.navigate().forward();

        System.out.println("After Forward: " + driver.getTitle());

        // 5. Refresh
        driver.navigate().refresh();

        System.out.println("After Refresh: " + driver.getTitle());

        // 6. Close browser
        //driver.quit();
    }
}