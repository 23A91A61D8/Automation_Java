import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;

import java.util.Set;

public class WindowHandlingDemo {

    public static void main(String[] args) {

        // 1. Launch browser
        WebDriver driver = new ChromeDriver();

        // 2. Open Google
        driver.get("https://www.google.com");

        // 3. Store parent window
        String parentWindow = driver.getWindowHandle();

        System.out.println("Parent Window: " + parentWindow);

        // 4. Open new tab
        driver.switchTo().newWindow(WindowType.TAB);

        // 5. Open YouTube
        driver.get("https://www.youtube.com");

        // 6. Get all window handles
        Set<String> allWindows = driver.getWindowHandles();

        // 7. Switch to parent window
        driver.switchTo().window(parentWindow);

        System.out.println("Parent Title: " + driver.getTitle());

        // 8. Switch to child window
        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                System.out.println("Child Title: " + driver.getTitle());

            }
        }

        // 9. Return to parent
        driver.switchTo().window(parentWindow);

        System.out.println("Returned to Parent Window");

        // 10. Close browser
        driver.quit();

    }
}
// output
//Parent Window: D3E91E7B4C3CA47182F581D163BDCCA4
//Parent Title: Google
//Child Title: YouTube
//Returned to Parent Window
// 1st it opens Chrome in chrome the 1st tab opens Google
// next tab opens Youtube and it returns to the google again and it Quits the chrome
