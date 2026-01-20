package VerifyTheWebpage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByUrl {
	public static void main(String[] args) throws Exception {
		
		String expected_url="https://demowebshop.tricentis.com";
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(expected_url);
		String actual_url= driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) {
			System.out.println("I am in the Targeted Webpage");
			driver.findElement(By.xpath("//a[@class='ico-register']")).click();
			System.out.println("Test Case is pass");
		}
		else {
			System.out.println("I am not in the Targeted Webpage");
			driver.close();
			throw new Exception("Test Case is fail");
		}
		Thread.sleep(4000);
		
		driver.close();
	}

}
