package JavaPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demco {

    public static void main(String[] args) {

        System.setProperty(
                "webdriver.chrome.driver",
                "C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe"
        );

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demoqa.com");

        // Click banner image
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("img.banner-image")
        )).click();

        // Click "Go To Registration" (same window)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Go To Registration')]")
        )).click();

        // driver.quit();
    }
}
