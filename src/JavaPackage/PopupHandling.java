package JavaPackage;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopupHandling {
	
public static void main(String[] args) throws InterruptedException {
		
		//Sitting the property of chrome driver and passing chrome driver path
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		// Launching chrome browser instance
		WebDriver driver = new ChromeDriver();


		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.get("https://demoqa.com/browser-windows");
		
		// step 1 tab handling 
		
		Thread.sleep(3000);
		driver.findElement(By.id("tabbutton")).click();
		// get the total no of open tab 
		Set<String> allWindowId = driver.getWindowHandles();
		String parentWindow = driver.getWindowHandle();
		System.out.println("All Window Id: " +allWindowId);
		System.out.println("Parent Window Id: "+ parentWindow);
		
		
}
}