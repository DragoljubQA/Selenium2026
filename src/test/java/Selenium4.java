import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium4 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("ITBootcamp");
        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);

        WebElement searchBox = driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea"));
        searchBox.sendKeys("ITBootcamp");
        searchBox.sendKeys(Keys.ENTER);

        // Lokatori / Selektori
        // Prvo trazimo element po ID-u
        // Prvi po prioritetu i najcesce jedinstven element
        WebElement searchBoxByID = driver.findElement(By.id("sb_form_q"));

        // Name - Drugi po prioritetu, nije nuzno jedinstven element
        WebElement searchBoxByName = driver.findElement(By.name("q"));

        // Class - Retko kad jedinstven element ali nam to moze biti korisno kad radimo sa listom elemenata
        WebElement searchBoxByClass = driver.findElement(By.className("sb_form_q"));

        // CSS - Mozemo da kreiramo svoj lokator koristeci tag, atribut i vrednost
        // Ako u HTML kodu imate sledece:
        // <textarea type="search" >
        // Tu nam je 'textarea' tag, 'type' je atribut, a 'search' je vrednost atributa
        // CSS selektor mozemo da napravimo u sledecoj formi: "tag[atribut='vrednost atributa']"
        WebElement searchBoxByCSS = driver.findElement(By.cssSelector("textarea[type='search']"));

        // Link text - Moze da se koristi na elementu koji ima 'a' tag, 'href' atribut
        // i taj element MORA da ima u sebi text, odnosno mora biti ispisan neki string
        // belom bojom u HTML kodu
        WebElement searchBoxByLinkText = driver.findElement(By.linkText("Wikipedia"));

        // Relative xpath - Skracena apsolutna putanja
        // Program trazi element koji se zavrsava sa datom putanjom, na pocetku je potrebno upisati dve kose crte
        WebElement searchBoxByRelativeXpath = driver.findElement(By.xpath("//div[1]/div/textarea"));

        // Absolut xpath - Apsolutna putanja od prvog elementa
        // Nestabilan lokator jer bilo kojom promenom u kodu program nece moci da nadje ovaj element
        // Moze se koristiti kad pravimo testove i zelimo sto pre da vidimo da li je test 'izvodljiv'
        // i ne zanimaju nas lokatori. Kad vidimo da je test uspesan onda bismo editovali ove lokatore
        WebElement searchBoxByAbsolutXpath = driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea"));

        // Element koji u sebi ima class atribut ali vrednost u sebi ima vise vrednosti
        // tj vrednost ima vise stringova (postoji razmak izmedju stringova)
        // onda taj element ne mozemo naci na sledeci nacin
        //WebElement searchBoxTooltip = driver.findElement(By.className("search icon tooltip"));
        // Dobicemo gresku 'Compound class names not permitted'
        // Da bismo nasli taj element moramo ga traziti preko CSS selektora
        // Umesto razmaka pisemo tacku i tacka ide na pocetak
        WebElement searchBoxTooltipByCSS = driver.findElement(By.cssSelector(".search.icon.tooltip"));

    }
}
