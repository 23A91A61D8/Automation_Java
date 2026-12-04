
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    By user = By.name("roll_no");
    By pass = By.name("password");
    By login = By.xpath("//button[@type='submit']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter username
    public void username(String username) {
        driver.findElement(user).sendKeys(username);
    }

    // Enter password
    public void password(String password) {
        driver.findElement(pass).sendKeys(password);
    }

    // Click login button
    public void login() {
        driver.findElement(login).click();
    }
}
