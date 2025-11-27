package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.Loginpage;
import pages.Homepage;

public class Logintest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @Test
    public void testValidLogin() {
        Loginpage login = new Loginpage(driver);

        login.enterUsername("student");
        login.enterPassword("Password123");
        login.clickLogin();

        Homepage home = new Homepage(driver);

        Assert.assertTrue(home.isLoginSuccessful(), "Login failed!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
