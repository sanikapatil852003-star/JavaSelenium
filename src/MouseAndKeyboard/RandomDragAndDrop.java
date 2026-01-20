package MouseAndKeyboard;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RandomDragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		
		List<WebElement> source = driver.findElements(By.xpath("]"));
		for(WebElement web : source) {
			web.click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
	}

}
