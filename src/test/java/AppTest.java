
import org.junit.Assert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class AppTest {

    WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(new File("src/main/resources/login.html").toURI().toString());

    }

    @Test
    public void validLogin() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("submit")).click();

        WebElement message = driver.findElement(By.id("message"));

        Assert.assertEquals(
            "Login successful. Welcome, admin!",
            message.getText()
        );

        System.out.println("Valid Login Successful");
    }

    @Test
    public void invalidPassword() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.id("submit")).click();

        WebElement message = driver.findElement(By.id("message"));

        Assert.assertEquals(
            "Login failed. Invalid username or password.",
            message.getText()
        );

        System.out.println("Invalid Password Test Successful");
    }

    @Test
    public void invalidUsername() {
        driver.findElement(By.id("username")).sendKeys("wronguser");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("submit")).click();

        WebElement message = driver.findElement(By.id("message"));

        Assert.assertEquals(
            "Login failed. Invalid username or password.",
            message.getText()
        );

        System.out.println("Invalid Username Test Successful");
    }

    @Test
    public void emptyFields() {
        driver.findElement(By.id("submit")).click();

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        boolean usernameInvalid = (Boolean) js.executeScript(
            "return arguments[0].validity.valueMissing;", username
        );

        boolean passwordInvalid = (Boolean) js.executeScript(
            "return arguments[0].validity.valueMissing;", password
        );

        Assert.assertTrue(usernameInvalid);
        Assert.assertTrue(passwordInvalid);

        System.out.println("Empty Fields Test Successful");
    }

    @After
    public void clean() {
        if (driver != null) {
            driver.quit();
        }
    }
}
