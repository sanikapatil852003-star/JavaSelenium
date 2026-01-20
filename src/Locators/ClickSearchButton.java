package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickSearchButton {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//Test Case is in serachField you search something then it will click on Search Button
		//Here we uses id because it is fastest way
		
	//	driver.findElement(By.id("small-searchterms")).sendKeys("sleeping pillow");
		
	
	//	driver.findElement(By.cssSelector("input[value='Search']")).click();
		
		//Shortcut for cssSelector
		
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Blanket");
		
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		
		Thread.sleep(3000);
		
		driver.close();
		
	}

}
