import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak6 {
    public static void main(String[] args) {

        /*
        Domaci
https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2
Testirati dodavanje knjige u korpu i da li se knjiga obrise kada obrisete kolacice.
         */

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");

        // Pre pocetka testa zelim da proverim da li je korpa prazna
        // da ne dodjem u situaciju da je korpa puna, ne radi dugme za dodavanje
        // i meni prodje test jer bih ocitao nesto u korpi

        // Proveravam da li na korpi pise 0 pre pocetka
        WebElement cartNumberBeforeAdding = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartNumberBeforeAdding.getText(), "0");

        // Odlazim na korpu da proverim da li je zaista prazna
        WebElement cart1 = driver.findElement(By.id("nav-cart"));
        cart1.click();
        WebElement emptyCartText = driver.findElement(By.id("sc-empty-cart"));
        Assert.assertTrue(emptyCartText.isDisplayed());

        driver.navigate().back();

        // Takodje kada proveravam korpu zelim da proverim da li sam dodao bas tu knjigu koju sam hteo
        // Iz tog razloga je potrebno da na ovom koraku pronadjem naziv knjige i sacuvam u string koji
        // cu kasnije koristiti za asertaciju
        WebElement itemName = driver.findElement(By.id("productTitle"));
        String itemNameText = itemName.getText();

        // Dodajem knjigu u korpu
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
        addToCartButton.click();

        // Proveravam da li je dodato nesto u korpu i da li se broj promenio sa 0 na 1
        WebElement itemAddedToCartMessage = driver.findElement(By.id("sw-atc-confirmation"));
        Assert.assertTrue(itemAddedToCartMessage.isDisplayed());
        WebElement cartNumberAfterAdding = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartNumberAfterAdding.getText(), "1");

        WebElement cart2 = driver.findElement(By.id("nav-cart"));
        cart2.click();

        // Sad proveravam da li sam dodao bas tu knjigu u korpu
        WebElement itemNameInCart = driver.findElement(By.className("a-truncate-cut"));
        String itemNameTextInCart = itemNameInCart.getText();
        Assert.assertEquals(itemNameTextInCart, itemNameText);

        // Nakon provera brisem cookies
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        // Onda proveravam da li je ponovo korpa prazna
        WebElement emptyCartTextAfterRemoval = driver.findElement(By.id("sc-empty-cart"));
        Assert.assertTrue(emptyCartTextAfterRemoval.isDisplayed());
        WebElement cartNumberAfterRemoval = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartNumberAfterRemoval.getText(), "0");

    }
}
