package XtendedTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFlow {

	public static void main(String[] args) throws InterruptedException {

		// Corrected path to chromedriver.exe
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\HP\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.xtendedspace.com/");

		driver.findElement(By.xpath("//a[@href='/login']")).click();

		// Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@name='PhoneNumber']")).sendKeys("9115056091");

		driver.findElement(By.xpath(
				"//button[@class='w-full  text-white  font-medium rounded-lg text-sm px-5 py-2.5 text-center bg-blue-600']"))
				.click();

		// Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//input[@name='otp1']")).sendKeys("1");
		driver.findElement(By.xpath("//input[@name='otp2']")).sendKeys("2");
		driver.findElement(By.xpath("//input[@name='otp3']")).sendKeys("3");
		driver.findElement(By.xpath("//input[@name='otp4']")).sendKeys("4");

		// System.out.println("Page Title: " + driver.getTitle())

	}
}