package JavaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	private static final String ExceptionConditions = null;

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		
		// Launching chrome browser instance
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		// Launch the browser
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys("gajendra");
		
		// Fetch input box attribute value 
		
		System.out.println(driver.findElement(By.id("email")).getAttribute("value"));
		
		// Use ExplicitWait
		
		WebDriverWait wt = new WebDriverWait(driver, 60);
		wt.until(ExceptionConditions.elementToBeclickable(By.id("pass"))).sendkeys("gajenra");
				}

}
