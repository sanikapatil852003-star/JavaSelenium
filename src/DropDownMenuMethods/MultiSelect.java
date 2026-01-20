package DropDownMenuMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/usr/Downloads/demo-1.html");
		Thread.sleep(3000);
		
		//Selecting Multiple options
		WebElement multiSelect= driver.findElement(By.id("multiple_cars"));
		//Constructor passing
		Select sel= new Select(multiSelect);
		//Here we are passing the text from html dom.
		sel.selectByVisibleText("Audi");
		Thread.sleep(1000);
		//Passing the actual value attribute value to this method.
		sel.selectByValue("bmw");
		Thread.sleep(1000);
		//In Select class the index is starting from 0.
		sel.selectByIndex(3);
		Thread.sleep(2000);
		
		//For Deselecting the Elements
//		sel.deselectByVisibleText("Audi");
//		Thread.sleep(1000);
//		sel.deselectByValue("bmw");
//		Thread.sleep(1000);
//		sel.deselectByIndex(3);
//		Thread.sleep(2000);
		
		//For Deselecting all
		sel.deselectAll();
		Thread.sleep(4000);
		driver.close();
	
	}

}
