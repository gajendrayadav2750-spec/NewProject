package JavaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginApplication {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
				
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.gmail.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.id("identifierId")).sendKeys("gajendrayadav5070@gmail.com");	
		//driver.findElement(By.xpath("button[text()='Next']")).sendKeys("click");
		
		//driver.findElement(By.class("VfPpkd-vQzf8d"));
		
		//nextButton.click();
		
	}
}
