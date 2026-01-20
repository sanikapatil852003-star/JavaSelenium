package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		//It is the targeted element which we have to click and hold
		WebElement source = driver.findElement(By.id("angular"));
		//It is the place where you have to drop or release the element
		WebElement target = driver.findElement(By.id("droparea"));
		//It will also work as dragAndDrop method
		act.clickAndHold(source).release(target).perform();
	}

}
