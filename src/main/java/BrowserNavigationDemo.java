
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigationDemo {

    public static void main(String[] args) throws InterruptedException {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // 1. Open Google
        driver.get("https://www.google.com");

        Thread.sleep(3000); // it is used to stop executing the next code 3 sec

        System.out.println("Page 1: " + driver.getTitle());

        // 2. Navigate to Amazon
        driver.navigate().to("https://www.amazon.in");

        Thread.sleep(5000);

        System.out.println("Page 2: " + driver.getTitle());

        // 3. Go Back
        driver.navigate().back();

        Thread.sleep(3000);

        System.out.println("After Back: " + driver.getTitle());

        // 4. Go Forward
        driver.navigate().forward();

        Thread.sleep(5000);

        System.out.println("After Forward: " + driver.getTitle());

        // 5. Refresh
        driver.navigate().refresh();

        Thread.sleep(5000);

        System.out.println("After Refresh: " + driver.getTitle());

        // 6. Close browser
        driver.quit();
    }
}
