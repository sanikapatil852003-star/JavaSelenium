package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenshot {
	public static void main(String[] args) throws IOException, InterruptedException {
		
		    String local = LocalDateTime.now().toString().replace(':', '-');
		    String dynamicName="searchField"+local;
		    System.out.println(local);
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			WebElement searchField = driver.findElement(By.xpath("//div[@class='search-box']"));
			//Here all the webElement are returning something like objects, so don't need to downcast.
			//We can access direct method of TakeScreenShot.
			File from= searchField.getScreenshotAs(OutputType.FILE);
			File to = new File("\\SanikaAutomation\\com.crm.SeleniumA13\\src\\ScreenShots\\"+dynamicName+".png");
			FileHandler.copy(from, to);
			Thread.sleep(3000);
			driver.close();
	}

}
