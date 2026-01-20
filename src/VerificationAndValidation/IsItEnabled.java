package VerificationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItEnabled {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement login= driver.findElement(By.className("ico-login"));
		
		//For Verification
		if(login.isEnabled()) {
			System.out.println("Login Elemenet is Enabled and Testcase is Pass");
			login.click();
		}
		else {
			driver.close();
			System.out.println("Login Elemenet is Not Enabled and Testcase is Fail");
		}
		driver.close();
	}

}
