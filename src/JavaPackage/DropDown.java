package JavaPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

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

		// 1st way

		List<WebElement> birthMonth = driver.findElements(By.xpath("//select[@id='month']/option"));
		Thread.sleep(3000);
		System.out.println("Total DropDown Values :" + birthMonth.size());
		birthMonth.get(2).click();

		// 2nd way

		WebElement bm = driver.findElement(By.xpath("//select[@id='month']"));
		Select month = new Select(bm);
		Thread.sleep(3000);
		month.selectByVisibleText("Apr"); // Apr
		Thread.sleep(3000);
		month.selectByValue("12"); // Dec
		Thread.sleep(3000);
		month.selectByIndex(7); // Aug

		System.out.println(month.getFirstSelectedOption().getText()); // Aug -current selected value

		// 3rd way

		List<WebElement> dropdown = month.getOptions();
		System.out.println("Total Dropdown values: " + dropdown.size());
		for (int i = 0; i < dropdown.size(); i++) {
			if (dropdown.get(i).getText().equalsIgnoreCase("sep")) {
				dropdown.get(i).click();
			}

		}
		
		
		// 4th Way
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//select[@id='month']")).sendKeys("Nov");

	}
}
