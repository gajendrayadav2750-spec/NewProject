package JavaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLite {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		// Launching chrome browser instance
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		Thread.sleep(2000);
		driver.manage().window().maximize();

		// Launch the browser
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");


	}

}
