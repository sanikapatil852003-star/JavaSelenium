package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogInAndPasswordVerification {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		
		String actual_url=driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) 
		{
			System.out.println("I am in the Login Page");
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		    Thread.sleep(2000);
		
		String expected_data="Sanika852003";
		WebElement password = driver.findElement(By.xpath("//input[@name='Password']"));
		password.sendKeys(expected_data);
		String actual_data=password.getAttribute("value");
		
		if(expected_data.equals(actual_data)) 
		{
			System.out.println("Password is Successfully Added and TestCase is Pass");
		}
		else
		{
			driver.close();
			throw new Exception("Password is not Added and TestCase is Fail");
		}
		}
		else
		{
			driver.close();
			throw new Exception("I am not in the Login Page");
		}
		Thread.sleep(2000);
		driver.close();
	}

}



