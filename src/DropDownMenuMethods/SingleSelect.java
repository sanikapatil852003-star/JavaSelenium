package DropDownMenuMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/usr/Downloads/demo-1.html");
		Thread.sleep(3000);
		
		//Storing the Dropdown menu option in the web element to perform single selection at a time.
		WebElement singleSelect= driver.findElement(By.id("standard_cars"));
		//Constructor passing
		Select sel= new Select(singleSelect);
		//Here we are passing the text from html dom.
		sel.selectByVisibleText("BMW");
		Thread.sleep(1000);
		//Passing the actual value attribute value to this method.
		sel.selectByValue("jgr");
		Thread.sleep(1000);
		//In Select class the index is starting from 0.
		sel.selectByIndex(7);
		Thread.sleep(2000);
		
		//isMultiple()
		//ReturnType is --> Boolean
		//For verification before the deselect action
		if(sel.isMultiple()) {
			System.out.println("Given Dropdown Menu is MultiSelect");
			sel.deselectByIndex(7);
		}
		else {
			System.out.println("Given Dropdown Menu is SingleSelect");
		}
		Thread.sleep(4000);
		driver.close();
	}
}
