package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogInAndEmailVerification {
public static void main(String[] args) throws Exception {
		
		String expected_Title="Demo Web Shop";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		String actual_Title=driver.getTitle();
		if(expected_Title.equals(actual_Title)) 
		{
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			System.out.println("I have Successfully Enter into Login Page");
			Thread.sleep(1000);
			
		String expected_data="sanikapatil852003@gmail.com";
		WebElement email = driver.findElement(By.xpath("//input[@name='Email']"));
		email.sendKeys(expected_data);
		Thread.sleep(2000);
		
		//Verify the TextField using getAttriute("Av") 
        String actual_data=email.getAttribute("value");
        
        //It is used to get attribute value at runtime
		System.out.println("email is:"+actual_data);           				
		if(expected_data.equals(actual_data)) 
		{
			System.out.println("Email is Successfully Added and TestCase is Pass");
		}
		else
		{
			driver.close();
			throw new Exception("Email is not Added and TestCase is Fail");
		}
		}
		else
		{
		driver.close();
		throw new Exception("I am not in Login Page");
		}
		
		driver.close();
}

}



