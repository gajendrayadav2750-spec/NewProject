package JavaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWeb {

    public static void main(String[] args) throws InterruptedException {
        
        // Setting the property for ChromeDriver and providing the driver path
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        
        // Launching Chrome browser instance
        WebDriver driver = new ChromeDriver();
        
        // Maximizing the browser window
        driver.manage().window().maximize();
        
        Thread.sleep(4000);
        
        // Opening Facebook in the browser
        driver.get("https://facebook.com/");
        
    }
}
