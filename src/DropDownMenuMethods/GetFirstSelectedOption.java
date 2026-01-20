package DropDownMenuMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetFirstSelectedOption {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/usr/Downloads/demo-1.html");
		Thread.sleep(2000);
		
		WebElement multiSelect= driver.findElement(By.id("multiple_cars"));
		Select sel=new Select(multiSelect);
		List<WebElement> options= sel.getOptions();
		int i=0;
		for(WebElement web: options) {
			sel.selectByIndex(i++);
			Thread.sleep(1500);
			//sel.getFirstSelectedOption();
		}
		WebElement firstSelect = sel.getFirstSelectedOption();
		String Text=firstSelect.getText();
		System.out.print("firstSelect:"+Text);
		Thread.sleep(3000);
		driver.close();
	}

}
