import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Selenium7 {
    public static void main(String[] args) throws InterruptedException {

        // Sleepers - ceka toliko vremena koliko zadamo dok program ne nastavi sa radom
        // Thread.sleep(5000) - iznos uvek pisemo u milisekundama, u ovom slucaju ce program sacekati 5 sekundi
        // Potrebno je da se u metodu doda exception

        // Implicit wait - ceka odredjeno vreme dok se ne pojavi element
        // odnosno ceka odredjeno vreme dok ne dobijemo "NoSuchElementException"
        // Definise se samo jednom na pocetku

        // Explicit wait - ceka odredjeno vreme dok se ne ispuni uslov
        // Definise se po potrebi koristeci objekat za cekanje
        // Najcesce cekamo da element postane vidljiv ili klikabilan

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        // Implicit wait
        // Pise se samo jedna linija koda nakon sto se inicijalizuje driver
        // Program ce sacekati maksimalno 30 sekundi da pronadje neki element
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Explicit wait
        // Objekat se kreira nakon sto se driver inicijalizuje, a koristi se po potrebi
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Ovde cekamo da element postane klikabilan (explicit wait)
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("menu-item-20"))));
        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();

        // Ovde cekamo da element postane vidljiv (explicit wait)
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Test Login Page"))));
        WebElement testLoginPageButton = driver.findElement(By.linkText("Test Login Page"));
        testLoginPageButton.click();

        // Sleepers
        // Program ce sacekati 3 sekunde pre nego sto nastavi
        Thread.sleep(3000);

        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String validUsername = "student";
        String validPassword = "Password123";

        usernameField.clear();
        usernameField.sendKeys(validUsername);
        passwordField.clear();
        passwordField.sendKeys(validPassword);
        submitButton.click();

        // Ovde cekamo da se URL promeni na ovaj zadati (explicit wait)
        wait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/practice-test-login/"));
    }
}
