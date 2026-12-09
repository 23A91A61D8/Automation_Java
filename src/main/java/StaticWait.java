import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWait {

    public static void main(String[] args)
            throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        Thread.sleep(5000);

        System.out.println("Wait completed");

        driver.quit();
    }
}
// The Output Will be It Opens The Chrome Google Browser and Execution Pauses For 5 seconds.
