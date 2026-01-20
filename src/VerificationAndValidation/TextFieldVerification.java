package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFieldVerification {
	public static void main(String[] args) throws Exception {
		
		String expected_data="Hoddie";
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement searchField = driver.findElement(By.xpath("//input[@name='q']"));
		searchField.sendKeys(expected_data);
		
		//We are not getting data by using getText() method. 
		//For getting actual value or data we can use this getAttribute() method.
		String actual_data= searchField.getAttribute("value");
		System.out.println("SearchField data is:"+ actual_data);
		
		if(expected_data.endsWith(actual_data)) {
			System.out.println("Data is Same and TestCase Pass");
		}
		else {
			driver.close();
			throw new Exception("Data is not Same an TestCase Fail");
		}
		Thread.sleep(2000);
		driver.close();
	}

}
