import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;

public class WindowHandling {

    public static void main(String[] args) {

        // 1. Launch Chrome
        WebDriver driver = new ChromeDriver();

        // 2. Open Google
        driver.get("https://www.google.com");

        // 3. Store parent window
        String parentWindow = driver.getWindowHandle();

        // 4. Open new tab
        driver.switchTo().newWindow(WindowType.TAB);

        // 5. Open YouTube
        driver.get("https://www.youtube.com");

        // 6. Print current page title
        System.out.println(driver.getTitle());

        // 7. Close browser
        driver.quit();
    }
}
// out comes will be
// in chrome browser the 1st tab will be google browser and 2nd tab will be youtube browser