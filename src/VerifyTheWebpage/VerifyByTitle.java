package VerifyTheWebpage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {
	public static void main(String[] args) throws Exception {
		
		String expected_title="Demo Web Shop";
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.get(expected_title);
		String actual_title= driver.getTitle();
		if(expected_title.equals(actual_title)) {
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
