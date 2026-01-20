package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {
	public static void main(String[] args) throws InterruptedException {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(1000);
		
		//WebElement register= driver.findElement(By.className("ico-register"));
		
		 WebElement register= driver.findElement(By.linkText("Register"));
		
		System.out.println("Text in targeted WebElement is:"+register.getText());
		
		Thread.sleep(3000);
		
		driver.close();
	}

}
