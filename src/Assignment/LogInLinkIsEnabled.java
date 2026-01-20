package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogInLinkIsEnabled {
	public static void main(String[] args) throws Exception {
		
	String expected_title="Demo Web Shop";
	ChromeDriver  driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	String actual_title= driver.getTitle();
	if(expected_title.equals(actual_title)) 
	{
		System.out.println("I am in the Targeted Webpage");
	
	
	WebElement login = driver.findElement(By.className("ico-login"));
	
	if(login.isEnabled()) {
		login.click();
		System.out.println("Login Element is Enabled and TestCase is Pass");
	}
	else {
		driver.close();
		throw new Exception("Login Element is not Enabled and TestCase is Fail");
	}
	
	}
	else {
		System.out.println("I am not in the Targeted Webpage");
	}
	
	Thread.sleep(2000);
		
	driver.close();	
	
}

}
