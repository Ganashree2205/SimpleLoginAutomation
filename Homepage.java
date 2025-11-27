package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {

    WebDriver driver;
    By successMsg = By.xpath("//h1[normalize-space()='Logged In Successfully']");

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginSuccessful() {
        return driver.findElement(successMsg).isDisplayed();
    }
}
