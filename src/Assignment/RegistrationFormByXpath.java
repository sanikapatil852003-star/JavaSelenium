package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationFormByXpath {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		//ClickOnRegisterLink
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
		
		Thread.sleep(1000);
		
		//ClickOnGender
		driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div/div[2]/div/div[2]/input")).click();
         
		Thread.sleep(1000);
		
		//FillTheFirstNameTextfield
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[2]/input")).sendKeys("Sanika");
		
		Thread.sleep(1000);
		
		//FillTheLastnameTextfield
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[3]/input")).sendKeys("Patil");
		
		Thread.sleep(1000);
		
		//FillTheEmailAddress
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[4]/input")).sendKeys("sanikapatil852003@gmail.com");
		
		Thread.sleep(1000);
		
		//FillThePasswordField
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[1]/input")).sendKeys("Sanika852003");
		
		Thread.sleep(1000);
		
		//FillTheConfirmPasswordField
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[2]/input")).sendKeys("Sanika852003");
		
		Thread.sleep(1000);
		
		//ClickOnRegisterButton
		driver.findElement(By.xpath("html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[4]/input")).click();
		
		Thread.sleep(2000);
		
		driver.close();
		
	}

}
