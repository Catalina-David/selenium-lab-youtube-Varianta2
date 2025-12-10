package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class YouTubeSearchTest {

    public static void main(String[] args) {
        // 1. Configurăm driverul pentru Chrome
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // 2. Deschidem youtube.com
            driver.get("https://www.youtube.com/");
            driver.manage().window().maximize();

            // 3. Găsim câmpul de search și scriem "computer"
            WebElement searchBox = driver.findElement(By.name("search_query"));
            searchBox.sendKeys("computer");
            searchBox.sendKeys(Keys.ENTER);

            // 4. Așteptăm să se încarce rezultatele (titlul paginii să conțină "computer")
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.titleContains("computer"));

            // 5. Verificăm dacă header-ul YouTube este afișat (logo)
            // Poți ajusta locatorul dacă se schimbă structura paginii
            WebElement headerLogo = driver.findElement(By.cssSelector("ytd-topbar-logo-renderer #logo-icon"));

            if (headerLogo.isDisplayed()) {
                System.out.println("TEST PASAT: Header-ul YouTube este afisat dupa cautare.");
            } else {
                System.out.println("TEST ESUAT: Header-ul YouTube NU este afisat.");
            }

        } catch (Exception e) {
            System.out.println("TEST ESUAT cu exceptie: " + e.getMessage());
        } finally {
            // 6. Inchidem browserul
            driver.quit();
        }
    }
}
