package JavaPackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingExcelFile {

	public static void main(String[] args) throws IOException {

		// specify the locator of excel file

		File src = new File("C:\\Users\\Gajendra Yadav\\Downloads\\Rits capital issue.xlsx");

		// Load file

		FileInputStream fis = new FileInputStream(src);

		// Load Work book

		XSSFWorkbook wb = new XSSFWorkbook(fis);

		// Load Worksheet

		XSSFSheet sh = wb.getSheet("sheet1");

		// Print the loaded sheet

		System.out.println(sh.getSheetName());

		// Print merge cell from excel

		System.out.println(sh.getRow(2).getCell(2).getStringCellValue());

		System.out.println(sh.getRow(2).getCell(4).getStringCellValue());

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Gajendra Yadav\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		String s = sh.getRow(1).getCell(1).getStringCellValue();

		driver.findElement(By.id("email")).sendKeys(s);

	}

}