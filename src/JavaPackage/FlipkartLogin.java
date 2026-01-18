package JavaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartLogin {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
        		"C:\\Users\\Gajendra Yadav\\eclipse-workspace\\NewProject\\chromedriver.exe");
        		
        		
         

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        Thread.sleep(2000);
        
        js.executeScript("window.scrollBy(0, 400);");
        
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//h5[text() = 'Elements']")).click();
        
        
        Thread.sleep(2000);
        
       driver.findElement(By.xpath("//span[text()='Text Box']")).click();
        
       
       Thread.sleep(2000);
       
       
       js.executeScript("window.scrollBy(0, 200);");
       
       Thread.sleep(2000);
       
       driver.findElement(By.cssSelector("input.mr-sm-2.form-control")).sendKeys("Ashutosh kumar jha");
       Thread.sleep(2000);
       
       driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("gajendrayadav@gmail.com");
       Thread.sleep(2000);
       
       driver.findElement(By.xpath("//textarea[@placeholder='Current Address']")).sendKeys("127/112 w1 Block Noida Sector 66");
       Thread.sleep(2000);
       
       driver.findElement(By.xpath("//textarea[@id = 'permanentAddress']")).sendKeys("127/112 w1 Block Noida Sector 66");
       Thread.sleep(2000);
       
       
       js.executeScript("window.scrollBy(0, 400);");
       
       Thread.sleep(2000);
       
       driver.findElement(By.xpath("//button[@id= 'submit']")).click();

       
       driver.findElement(By.xpath("//span[text()='Check Box']")).click();
       
       js.executeScript("window.scrollBy(0, 200);");
      
     
       driver.findElement(By.xpath("//*[name()='svg' and contains(@class,'rct-icon-uncheck')]")).click();
       
       js.executeScript("window.scrollBy(0, -200);");
       
       
       driver.findElement(By.xpath("//span[text()= 'Radio Button']")).click();
       
       js.executeScript("window.scrollBy(0, 100);");
       
      // driver.findElement(By.xpath("//label[text()='Yes']")).click();
       
       driver.findElement(By.xpath("//label[text()='Impressive']")).click();
       
       driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
       
       driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();
       
       driver.findElement(By.xpath("//input[@id= 'firstName']")).sendKeys("Gajendra Yadav");
       
       driver.findElement(By.xpath("//input[@id= 'lastName']")).sendKeys("yadav");
       
       driver.findElement(By.xpath("//input[@id= 'userEmail']")).sendKeys("gajendra.yadav@gmail.com");
       
       driver.findElement(By.xpath("//input[@id= 'age']")).sendKeys("29");
       
       driver.findElement(By.xpath("//input[@id= 'salary']")).sendKeys("20000");
       
       driver.findElement(By.xpath("//input[@id= 'department']")).sendKeys("Xtendedspace.com");
       
       driver.findElement(By.xpath("//button[@id='submit']")).click();
          
    }
}
