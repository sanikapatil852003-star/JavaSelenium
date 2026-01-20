package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class MouseHoveringForMyntra {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.get("https://www.myntra.com/");
	Thread.sleep(2000);
//	Actions act= new Actions(driver);
//	WebElement genz =driver.findElement(By.xpath("//a[@data-group='genz']"));
//	act.moveToElement(genz).perform();
//	Thread.sleep(2000);
//	driver.close();
	
	List<WebElement> section = driver.findElements(By.xpath("//a[@class='desktop-main']"));
	for(WebElement web : section) {
		web.click();
		Thread.sleep(2000);
		driver.navigate().back();
	}
	
	Thread.sleep(1000);
	driver.close();
	
}
}
