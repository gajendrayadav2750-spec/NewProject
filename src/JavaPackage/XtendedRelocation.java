package JavaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XtendedRelocation {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://devlopment.d3fsmgl9ewfa17.amplifyapp.com/");
		
		//driver.findElement(By.xpath("//button[contains(@class, 'nav-tab') and text()='Relocation']"));
		
		//driver.findElement(By.xpath("//button[text()='Relocation']")).click();
		//driver.findElement(By.xpath("//button[contains(text(),'Relocation')]")).click();
		//driver.findElement(By.xpath("//button[@class='flex items-center nav-tab justify-between border-b border-gray-100 w-full py-2 header-nav text-gray-900 rounded hover:bg-gray-100 md:hover:bg-transparent md:border-0 md:hover:text-blue-700 md:p-0 md:w-auto dark:text-white']")).click();
		driver.findElement(By.xpath(""))
		
/*
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9115056091");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
*/

	}

}
