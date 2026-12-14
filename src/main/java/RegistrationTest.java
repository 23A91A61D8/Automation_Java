// Using Checkboxes, Dropdowns, Radio Buttons
import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.Alert;

public class RegistrationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open HTML registration file
        driver.get("file:///E:/Automation_Testing/Automtion_Java/src/main/resources/registration.html");

        // Enter name
        driver.findElement(By.id("name"))
                .sendKeys("Sowjanya");

        // Select country
        WebElement country = driver.findElement(By.id("country"));
        Select select = new Select(country);
        select.selectByVisibleText("India");

        // Select gender
        WebElement female = driver.findElement(By.id("female"));

        if (!female.isSelected()) {
            female.click();
        }

        // Select Java checkbox
        WebElement java = driver.findElement(By.id("java"));

        if (!java.isSelected()) {
            java.click();
        }

        // Select Selenium checkbox
        WebElement selenium = driver.findElement(By.id("selenium"));

        if (!selenium.isSelected()) {
            selenium.click();
        }

        // Click Submit
        driver.findElement(By.id("submit")).click();

        // Handle alert
        Alert alert = driver.switchTo().alert();

        System.out.println(alert.getText());

        alert.accept();

        // Close browser
        //Thread.sleep(5000);

        //driver.quit();
    }
}
