package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssTraversing {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector(".poll-options>li>input")).click();

		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(2)>input")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(3)>input")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector(".poll-options>li:nth-child(4)>input")).click();
		
		driver.findElement(By.id("vote-poll-1")).click();
		
		Thread.sleep(2000);
		
		driver.close();
	}

}
