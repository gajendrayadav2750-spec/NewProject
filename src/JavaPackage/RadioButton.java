package JavaPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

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
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		// 1st Way
		
		driver.findElement(By.xpath("//input[@value='1']")).click();
		driver.findElement(By.xpath("//input[@value='2']")).click();
		driver.findElement(By.xpath("//input[@value='-1']")).click();
		
		//2nd Way Appropriate Approach
		
		List<WebElement> radios = driver.findElements(By.xpath("//label[@class='_58mt']"));
		System.out.println("Total Radio Buttons: " + radios.size());
		String expResult = "Female";
		for(int i = 0; i <radios.size(); i++) {
			if(radios.get(i).getText().equalsIgnoreCase(expResult)) {
				radios.get(i).click();
				System.out.println(expResult + "clicked");
			}
		}	

	}
}
