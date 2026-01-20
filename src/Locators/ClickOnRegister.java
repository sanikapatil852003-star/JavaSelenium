package Locators;

import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnRegister {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		//WebElement register =driver.findElement(By.className("ico-register"));
		//register.click();
		
		//WebElement searchField =driver.findElement(By.className("search-box-text"));
		//searchField.sendKeys("Mobile");
		
		driver.findElement(By.name("q")).sendKeys("Chocolate");
		Thread.sleep(2000);
		
		driver.findElement(By.id("pollanswer-3")).click();
		
		
		Thread.sleep(2000);
		
		driver.close();
	}

}
