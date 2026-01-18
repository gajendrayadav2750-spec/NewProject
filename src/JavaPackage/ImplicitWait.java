package JavaPackage;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

			// Launching chrome browser instance
			WebDriver driver = new ChromeDriver();

			// Maximize the window
			driver.manage().window().maximize();

			// Launch the browser
			driver.get("https://www.google.com/");

			//Thread.sleep(30000) -- Always it will wait for 30 seconds - not recommended
			driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
			driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("How stuff work");
			
			// Handle Auto suggestions
			List<WebElement> allsuggestions = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
			System.out.println("Total element found : " + allsuggestions.size());
			
			for(int i = 0; i < allsuggestions.size();i++) {
				String expResult = "How stuff works science";
				if(allsuggestions.get(i).getText().equalsIgnoreCase(expResult)) {
					allsuggestions.get(i).click();
					break;
				}
			
			}

	}
}
