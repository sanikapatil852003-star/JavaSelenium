package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tagname {
	public static void main(String[] args) throws InterruptedException {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Waiting condition
		Thread.sleep(2000);
		
		//Enter into DemoWebShoppage
		driver.get("https://demowebshop.tricentis.com/");
		
		//For Finding the element by types and store it in the reference 
		WebElement searchField = driver.findElement(By.tagName("input"));
		searchField.sendKeys("Idly Vada");
		
		//Waiting condition
        Thread.sleep(3000);
        
		//Close the browser
        driver.close();
	}

}
