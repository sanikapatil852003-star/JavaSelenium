package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(3000);
		Actions act=new Actions(driver);
//		WebElement selenium= driver.findElement(By.id("node"));
//		//It will scroll UpTo where the element is present
//		act.scrollToElement(selenium).perform();
		
		//ScrollDown the element
		WebElement footer= driver.findElement(By.xpath("//a[@title='Sakinalium Demo Site']"));
		act.scrollToElement(footer).perform();
		Thread.sleep(2000);
		//ScrollUp the element
		WebElement home= driver.findElement(By.xpath("//a[text()='Home']"));
		act.scrollToElement(home).perform();
		Thread.sleep(3000);
		
	}

}
