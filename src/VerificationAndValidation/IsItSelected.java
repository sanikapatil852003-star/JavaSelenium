package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItSelected {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		
		//For Verification
		if(excellent.isSelected()) {
			System.out.println("Excellent Element is Selected and TestCase Pass");
		}
		else {
			driver.close();
			System.out.println("Excellent Element is Not Selected and TestCase Fail");
		}
		driver.close();
	}

}
