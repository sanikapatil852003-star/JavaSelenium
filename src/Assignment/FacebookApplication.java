package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookApplication {
	public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(2000);
		
		//ClickOnCreateNewAccount
		driver.findElement(By.linkText("Create new account")).click();
		
		Thread.sleep(2000);
		//FillTheFirstName
		driver.findElement(By.name("firstname")).sendKeys("Rahul");
		
		Thread.sleep(1000);
		//FillTheLastname
		driver.findElement(By.name("lastname")).sendKeys("Kumbhar");
		
		Thread.sleep(1000);
		//FillTheBirth_Day
		driver.findElement(By.name("birthday_day")).sendKeys("28");
		
		Thread.sleep(1000);
		//FillTheBirth_Month
		driver.findElement(By.name("birthday_month")).sendKeys("Aug");
		
		Thread.sleep(1000);
		//FillTheBirth_Year
		driver.findElement(By.id("year")).sendKeys("2003");
		
		Thread.sleep(1000);
		//ClickOnTheGender
		driver.findElement(By.cssSelector("input[value='2']")).click();
		
		Thread.sleep(1000);
		//EnterTheEmailAddress
		driver.findElement(By.name("reg_email__")).sendKeys("Rahul@gmail.com");
		
		Thread.sleep(1000);
		//EnterNewPassword
		driver.findElement(By.id("password_step_input")).sendKeys("Rahul852003");
		
		Thread.sleep(2000);
		
		driver.close();
		
	    
	}
}
	
