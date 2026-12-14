
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FileUpload {

    public static void main(String[] args) {

        // 1. Launch Chrome
        WebDriver driver = new ChromeDriver();

        try {

            // 2. Maximize browser
            //driver.manage().window().maximize();

            // 3. Open EasyUpload website
            driver.get("https://easyupload.io/");

            // 4. Wait for page loading
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            // 5. Find file input element
            WebElement upload = wait.until(
                    d -> d.findElement(
                            By.cssSelector("input[type='file']")
                    )
            );

            // 6. Upload PDF file
            upload.sendKeys(
                    "D:\\A.Venkata_Lakshmi(DA).pdf"
            );

            System.out.println("PDF file selected successfully!");

            // 7. Wait for manual verification if CAPTCHA appears
            System.out.println(
                    "Complete CAPTCHA or verification manually if required."
            );

            // Keep browser open for manual verification
            Thread.sleep(60000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // 8. Close browser
            // driver.quit();
        }
    }
}
// opens the Browser and Upload the File and quits the browser.
