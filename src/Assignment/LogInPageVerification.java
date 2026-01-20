package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogInPageVerification {
		
		public static void main(String[] args) throws Exception {
			
			String expected_url="https://demowebshop.tricentis.com/login";
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			WebElement login = driver.findElement(By.xpath("//a[@class='ico-login']"));
			login.click();
			String actual_url=driver.getCurrentUrl();
			if(expected_url.equals(actual_url)) 
			{
				System.out.println("I have Successfully Enter into Login Page");
			}
			else
			{
			driver.close();
			throw new Exception("I am not in Login Page");
			}
			
			Thread.sleep(2000);
			driver.close();
			
		}
	}


