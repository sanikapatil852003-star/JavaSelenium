package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickLogIn {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Log in")).click();
		
		driver.findElement(By.id("Email")).sendKeys("sanikapatil852003@gmail.com");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Password")).sendKeys("Sanika852003");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("RememberMe")).click();
		
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		
		Thread.sleep(2000);
		
		driver.close();
	}

}
