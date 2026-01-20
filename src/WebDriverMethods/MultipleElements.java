package WebDriverMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		List<WebElement> poll = driver.findElements(By.xpath("//input[@name='pollanswers-1']"));
		for(WebElement web: poll) {
			web.click();
			Thread.sleep(1000);
		}
		Thread.sleep(3000);
		driver.close();
	}

}
