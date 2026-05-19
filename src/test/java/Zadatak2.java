import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    public static void main(String[] args) {

        //Zadatak 2
//Otvoriti browser i jos 5 tabova
//Na svakom tabu otvoriti URL po zelji
//Zatvoriti sve tabove osim onog gde je otvoren Google

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://www.google.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://www.youtube.com/");

        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://www.linkedin.com/");

        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://www.joberty.com/");

        driver.switchTo().window(listaTabova.get(4));
        driver.navigate().to("https://www.google.com/");

        driver.switchTo().window(listaTabova.get(5));
        driver.navigate().to("https://www.mvnrepository.com/");

        // Ako bismo hteli da zatvorimo x tabova, ne mozemo uraditi na naredni nacin
        /*driver.close();
        driver.close();
        driver.close();*/
        // Jer kad zatvorimo tab, driveru je fokus i dalje na njemu
        // Zato moramo da promenimo fokus driver nakon zatvaranja na sledeci nacin

        /*driver.close();
        driver.switchTo().window(listaTabova.get(4));
        driver.close();
        driver.switchTo().window(listaTabova.get(3));
        driver.close();
        driver.switchTo().window(listaTabova.get(2));
        driver.close();
        driver.switchTo().window(listaTabova.get(1));
        driver.close();*/

        // Primecujem da se code ponavlja, a menja se samo jedan broj u liniji
        // Onda mogu da ubacim taj deo u petlju

//        for (int i = 1; i < listaTabova.size(); i++) {
//            driver.switchTo().window(listaTabova.get(i));
//            driver.close();
//        }

        // Ovaj nacin je ispravan za zadatak SAMO ako je google link na prvom mestu i ne ponavlja se kasnije
        // Ako bismo hteli da se osiguramo da zatvaramo linkove koji nisu google onda moramo imati i neke provere

        // Pravimo petlju koja ce proci kroz sve tabove, proverice svaki URL i ako URL nije google onda ce
        // zatvoriti taj tab
        for (int i = 0; i < listaTabova.size(); i++) {
            driver.switchTo().window(listaTabova.get(i));
            if (!driver.getCurrentUrl().equals("https://www.google.com/")) {
                // Obratiti paznju da link mora da ima / na kraju jer driver tako vidi URL
                driver.close();
            }
        }

        // Mozemo i da prosledimo deo URLa ali nije najbolja opcija jer moze postojati link
        // koji nije google, a u sebi sadrzi taj string i onda bi se taj URL provukao
        /*for (int i = 0; i < listaTabova.size(); i++) {
            driver.switchTo().window(listaTabova.get(i));
            if (!driver.getCurrentUrl().contains("google")) {
                driver.close();
            }
        }*/

    }
}
