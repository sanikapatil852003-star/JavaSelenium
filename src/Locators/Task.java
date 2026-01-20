package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("gender-female")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("FirstName")).sendKeys("Sanika");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("LastName")).sendKeys("Patil");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Email")).sendKeys("sanikapatil852003@gmail.com");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Password")).sendKeys("Sanika852003");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Sanika852003");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("register-button")).click();
		
		Thread.sleep(2000);
		
		driver.close();	
		
	}

}
