package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogInWithEmailAndPasswordVerification {
	public static void main(String[] args) throws Exception {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		
		String expected_email="sanikapatil852003@gmail.com";
		WebElement email = driver.findElement(By.xpath("//input[@name='Email']"));
		email.sendKeys(expected_email);
		//Verify the TextField using getAttriute("Av")
		//It is used to get attribute value at runtime
		String actual_email=email.getAttribute("value"); 
		System.out.println("Email is:"+actual_email);
		
		//Verification of Email
		if(expected_email.equals(actual_email)) 
		{
			System.out.println("Email is Successfully Added and TestCase is Pass");
		}
		else
		{
			driver.close();
			throw new Exception("Email is not Added and TestCase is Fail");
		}
		
		String expected_psswrd="Sanika852003";
		WebElement password = driver.findElement(By.xpath("//input[@name='Password']"));
		password.sendKeys(expected_psswrd);
		Thread.sleep(2000);
		String actual_psswrd=password.getAttribute("value");
		System.out.println("Password is:"+actual_psswrd);
		
		//Verification of Password
		if(expected_psswrd.equals(actual_psswrd)) 
		{
			System.out.println("Password is Successfully Added and TestCase is Pass");
		}
		else
		{
			driver.close();
			throw new Exception("Password is not Added and TestCase is Fail");
		}
		
		Thread.sleep(2000);
		
		//To verify whether the Log in is Successful or not.
		try {
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
	        System.out.println("Login is Successful");                
		} catch (Exception e) {
			driver.close();
			throw new Exception("Login is Unsuccessful");
			
		}
		
		Thread.sleep(2000);
		driver.close();
		
	}
}

