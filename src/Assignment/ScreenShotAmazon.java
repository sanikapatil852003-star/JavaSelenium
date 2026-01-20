package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotAmazon {
	//Write a script for amazon page
	//open the browser 
	//maximize
	//enter into amazon page
	//Search for bike
	//inside the searchfield
	//take the screenshot of the bike page
	//close the browser
	
	
		public static void main(String[] args) throws IOException, InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.amazon.in/");
			driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Bike");
			driver.findElement(By.id("nav-search-submit-button")).click();
			TakesScreenshot ts = (TakesScreenshot) driver;
			File from = ts.getScreenshotAs(OutputType.FILE);
			File to = new File("C:\\SanikaAutomation\\com.crm.SeleniumA13\\src\\ScreenShots\\AmazonBike.png");
			FileHandler.copy(from, to);
			Thread.sleep(3000);
			driver.quit();
		}
	}


