import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Selenium11 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        // Promenjen browser jer Chrome pravi problem pri logovanju
        WebDriverManager.firefoxdriver().setup();
    }

    @BeforeMethod
    public void pageSetUp() {
        // Ovde smo takodje promenili objekat da kreira firefox driver
        driver = new FirefoxDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void userCanLogIn() {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        usernameField.clear();
        usernameField.sendKeys("standard_user");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        WebElement cartButton = driver.findElement(By.id("shopping_cart_container"));
        Assert.assertTrue(cartButton.isDisplayed());
    }

    @Test(priority = 2)
    public void userCanLogOut() {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        usernameField.clear();
        usernameField.sendKeys("standard_user");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        // Prvo mora da se klikne na dugme da bi se pojavilo dugme za log out
        WebElement hamburgerMenu = driver.findElement(By.id("react-burger-menu-btn"));
        hamburgerMenu.click();

        // Ovaj waiter moze biti interesantan i namerno sam napravio ovim redosledom
        // Inace biste prvo pozvali wait pa tek onda kreirali webelement
        // Ali u ovom slucaju taj element postoji u kodu i vidljiv je u htmlu kad se ulogujemo
        // Zato mozemo da prvo napravimo objekat webelement
        // Pa tek onda da kazemo da se saceka taj element
        WebElement logOutButton = driver.findElement(By.id("logout_sidebar_link"));
        wait.until(ExpectedConditions.elementToBeClickable(logOutButton));
        logOutButton.click();
        // Ovaj element smo ponovo inicijalizovali da bismo izbegli gresku sa 'stale element'
        loginButton = driver.findElement(By.id("login-button"));
        Assert.assertTrue(loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 3)
    public void userCannotLogInWithLockedUser() {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        usernameField.clear();
        usernameField.sendKeys("locked_out_user");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        WebElement error = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(error.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.manage().deleteAllCookies();
        driver.quit();
    }

}
