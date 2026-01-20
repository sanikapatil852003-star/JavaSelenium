package JavaScriptMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoAppDatePicker {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Explore more']")).click();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Date Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='react-datepicker-wrapper']")).click();
		Thread.sleep(1000);
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		WebElement disableElement = driver.findElement(By.id("datepicker1"));
//		js.executeScript("arguments[0].value='12/12/2025';", disableElement);
//		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Dropdown DatePicker']")).click();
		driver.findElement(By.xpath("//span[@class='react-datepicker__month-read-view--down-arrow']")).click();
	}

}
