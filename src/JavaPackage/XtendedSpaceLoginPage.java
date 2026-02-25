package JavaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XtendedSpaceLoginPage {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://devlopment.d3fsmgl9ewfa17.amplifyapp.com/");

		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9115056091");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		/*
		 * driver.findElement(By.xpath("otpContainer text-center")).click();
		 * driver.findElement(By.xpath("//input[@name='otp1']")).sendKeys("1");
		 * driver.findElement(By.xpath("//input[@name='otp2']")).sendKeys("2");
		 * driver.findElement(By.xpath("//input[@name='otp3']")).sendKeys("3");
		 * driver.findElement(By.xpath("//input[@name='otp4']")).sendKeys("4");
		 */

		String otp = "1234";

		// Enter each digit into the correct input field
		driver.findElement(By.xpath("//input[@name='otp1']")).sendKeys(Character.toString(otp.charAt(0)));
		driver.findElement(By.xpath("//input[@name='otp2']")).sendKeys(Character.toString(otp.charAt(1)));
		driver.findElement(By.xpath("//input[@name='otp3']")).sendKeys(Character.toString(otp.charAt(2)));
		driver.findElement(By.xpath("//input[@name='otp4']")).sendKeys(Character.toString(otp.charAt(3)));
	}

}

