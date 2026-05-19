import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Selenium10 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");
    }

    @BeforeMethod
    public void pageSetUp() {
        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();
        WebElement testLoginPageButton = driver.findElement(By.linkText("Test Login Page"));
        testLoginPageButton.click();
    }

    @Test(priority = 1)
    public void userCanLogIn() {
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());
        WebElement loggedInMessage = driver.findElement(By.className("has-text-align-center"));
        Assert.assertTrue(loggedInMessage.isDisplayed());
    }

    @Test(priority = 2)
    public void userCanLogOut() {
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        logOutButton.click();

        WebElement loginForm = driver.findElement(By.id("login"));
        Assert.assertTrue(loginForm.isDisplayed());
    }

    @Test(priority = 3)
    public void userCannotLogInWithInvalidUsername() {
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("NOT student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        Assert.assertTrue(submitButton.isDisplayed());
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("error"))));
        WebElement error = driver.findElement(By.id("error"));
        Assert.assertTrue(error.isDisplayed());
        String errorMessage = error.getText();
        Assert.assertEquals(errorMessage, "Your username is invalid!");
    }

    @Test(priority = 4)
    public void userCannotLogInWithInvalidPassword() {
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("password");
        submitButton.click();

        Assert.assertTrue(submitButton.isDisplayed());
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("error"))));
        WebElement error = driver.findElement(By.id("error"));
        Assert.assertTrue(error.isDisplayed());
        String errorMessage = error.getText();
        Assert.assertEquals(errorMessage, "Your password is invalid!");
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

}
