package DropDownMenuMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectingOneByOneDropdownMenu {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/usr/Downloads/demo-1.html");
		Thread.sleep(2000);
		List<WebElement> dropdown = driver.findElements(By.xpath("//select[@id='standard_cars']"));
		for(WebElement web: dropdown) {
			web.click();
			Thread.sleep(1000);
		}
		Thread.sleep(3000);
		driver.close();
	}

}
