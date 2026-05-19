import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.ArrayList;

public class Selenium5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");

        WebElement searchButton = driver.findElement(By.id("search_icon"));
        searchButton.click();

        WebElement wikipediaLink = driver.findElement(By.linkText("Wikipedia"));
        wikipediaLink.click();

        ArrayList<String> tabList = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabList.get(1));

        WebElement wikipediaSearchBox = driver.findElement(By.id("searchInput"));
        wikipediaSearchBox.sendKeys("Nikola Tesla");

        WebElement searchButton1 = driver.findElement(By.cssSelector("button[type='submit']"));
        searchButton1.click();

        //--------------------------------

        Thread.sleep(1000);

        // Asertacije su obavezan deo testa, sluze nam da bismo proverili validnost testova
        // Najcesce proveravamo prisutnost nekog elementa ili poredjenje elementa sa ocekivanim rezultatom
        // Assert.assertTrue funkcija ocekuje da iskaz bude tacan, na primer ocekujemo da se element pojavi
        // U zagradi pored webelementa dodajemo .isDisplayed() gde dobijamo true ili false da li je element prisutan
        // Imajte u vidu da ako test padne na ovoj asertaciji, moze biti do cekanja
        // da jednostavno program je krenuo u potragu pre nego sto se element pojavio

        // Assert.assertEquals proverava da li su dva prosledjena elementa jednaka
        // Suprotno od toga imamo Assert.assertNotEquals gde proveravamo da li dva elementa nisu jednaka
        // Tu cemo uglavnom proveravati stringove gde je na webelement potrebno dodati .getText() da bismo izvukli string

        // Assert.assertFalse gde mi OCEKUJEMO da dobijemo vrednost false
        // To ne znaci da ocekujemo da test padne

        String expectedURL = "https://en.wikipedia.org/wiki/Nikola_Tesla";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement pageTitle = driver.findElement(By.id("firstHeading"));
        Assert.assertEquals(pageTitle.getText(), "Nikola Tesla");

        WebElement pageImage = driver.findElement(By.className("infobox-image"));
        Assert.assertTrue(pageImage.isDisplayed());

        //-------------------------------

        String expectedAltText = "Head-and-shoulder photograph of a slender man with dark hair and moustache, dark suit and white-collar shirt";
        String actualAltText = pageImage.findElement(By.tagName("img")).getAttribute("alt");
        Assert.assertEquals(actualAltText, expectedAltText);
    }
}
