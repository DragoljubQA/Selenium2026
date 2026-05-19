import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Selenium2 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");

        // JavascriptExecutor nam pomaze da posaljemo skriptu koja ce uraditi neku akciju
        // koju ne mozemo uraditi 'jednostavnijim' koracima, kao sto je otvaranje tabova
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        // Obratite paznju kako pisete skripte jer ne postoji provera da li ste dobro ukucali skriptu
        // Ako pogresno napisete program ce izvrsiti tu skriptu i nece prijaviti gresku

        // U ovom koraku kada saljem komandu da se ode na drugi link vidim da se link menja na pocetnom tabu gde je bio Google
        driver.navigate().to("https://www.youtube.com/");

        // Da bih radio sa ostalim tabovima moram da prebacim fokus drivera na ostale tabove
        // To radim tako sto napravim listu koju ce driver da napuni sa TRENUTNO otvorenim tabovima
        // Napomena da ce ova lista krenuti od indexa 0
        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());

        // Ako odstampam listu mogu da vidim ID svakog otvorenog taba
        System.out.println(listaTabova);

        // Ako hocu da promenim fokus drivera potrebno je da to uradim na sledeci nacin
        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://youtube.com");

        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://www.linkedin.com");

        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://www.joberty.com");

        driver.close();
        // .close() akcija ce zatvoriti trenutni tab
        // .quit() akcija ce zatvoriti citav browser

        // 0
        // 0 - 1
        // 0 - 1 - 2 -- rucno otvaranje tabova

        // 0 - 1
        // 0 - 2 - 1
        // 0 - 3 - 2 - 1 -- driver otvara novi tab odmah do sebe, a fokus mu je uvek na indexu 0 dok otvara tabove

    }
}
