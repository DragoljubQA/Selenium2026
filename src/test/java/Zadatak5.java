import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        WebElement logInButton = driver.findElement(By.linkText("Log in"));
        logInButton.click();

        Thread.sleep(5000);

        String validUsername = "";
        String validPassword = "";
        WebElement usernameOrEmailField = driver.findElement(By.id("usernameOrEmail"));
        usernameOrEmailField.clear();
        usernameOrEmailField.sendKeys(validUsername);

        WebElement continueButton = driver.findElement(By.cssSelector("button[type='submit']"));
        continueButton.click();

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys(validPassword);
        continueButton.click();

        wait.until(ExpectedConditions.urlToBe("https://wordpress.com/home/dragoljubqa.wordpress.com"));

        WebElement profile = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(profile.isDisplayed());
        Assert.assertTrue(profile.getText().contains(validUsername));

        WebElement parentElement = driver.findElement(By.className("domain-upsell-illustration"));
        WebElement pageBlog = parentElement.findElement(By.tagName("text"));
        Assert.assertEquals(pageBlog.getText(), validUsername + ".blog");

        //-------------------------------

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

    }
}
