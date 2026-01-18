package JavaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenFacebook {

	public static void main(String[] args) throws InterruptedException {
		
		//Sitting the property of chrome driver and passing chrome driver path
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64.chrome.exe");
		
		// Launching chrome browser instance
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		Thread.sleep(2000);
		driver.manage().window().maximize();

		// Launch the browser
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");

		// Launch the google.cow
		Thread.sleep(2000);
		driver.navigate().to("https://www.google.com/");

		// Refresh the page
		Thread.sleep(2000);
		driver.navigate().refresh();

		// Navigate the page
		Thread.sleep(3000);
		driver.navigate().back();

		// Navigate Forword
		Thread.sleep(3000);
		driver.navigate().forward();

		
		//find the title
		Thread.sleep(2000);
		driver.getTitle();
		
		//Get the current url
		Thread.sleep(2000);
		System.out.println(driver.getCurrentUrl());
		
		//Fetch the title of the webpage
		System.out.println(driver.getTitle());
		
		//Closed the browser
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
