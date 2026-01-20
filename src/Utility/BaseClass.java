package Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	     public static ChromeDriver driver=null;
	public static void preCondition() throws InterruptedException {
		//Open the Browser
		driver=new ChromeDriver();
		//Maximize the browser
		driver.manage().window().maximize();
		//Waiting Condition
		Thread.sleep(1000);
		//Enter into DWS page
		driver.get("https://demowebshop.tricentis.com/");
	}
	public static void login()
	{
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("sanikapatil852003@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Sanika852003");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void logout()
	{
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
	}
	public static void postCondition()
	{
		driver.quit();
	}
	

}
