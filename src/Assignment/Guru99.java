package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru99 {
	public static void main(String[] args) throws InterruptedException {
//		write script for guru99
//		open the browser
//		Maximize
//		enter into demo.guru99.COM
//		perform righClick action on right click me element
//		click all the elements one by one like edit,cut,copy,paste,delete,quit
//		while clicking pop-pup will be displayed
//		once the PopUp is displayed fetch the text of all the browsers up and handle the pop up
//		close the browser
		 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		List<WebElement> rightclick=driver.findElements(By.xpath("//span[text()='right click me']"));
		for(WebElement web:rightclick) {
			Thread.sleep(2000);
			act.contextClick(web).perform();

			driver.findElement(By.xpath("//span[text()='Edit']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			act.contextClick(web).perform();
			
			driver.findElement(By.xpath("//span[text()='Cut']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			act.contextClick(web).perform();
			
			driver.findElement(By.xpath("//span[text()='Copy']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			act.contextClick(web).perform();

			driver.findElement(By.xpath("//span[text()='Paste']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			act.contextClick(web).perform();
			
			driver.findElement(By.xpath("//span[text()='Delete']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);
			act.contextClick(web).perform();
			
			driver.findElement(By.xpath("//span[text()='Quit']")).click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
			Thread.sleep(2000);

	}
		driver.close();
	}
}
