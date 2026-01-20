package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {
	public static void main(String[] args) throws Exception {
		
		String expected_url="https://demowebshop.tricentis.com/";
		String expected_title="Demo Web Shop";
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.get(expected_url);
		String actual_title= driver.getTitle();
		if(expected_title.equals(actual_title)) 
		{
			System.out.println("I am in the Targeted Webpage");

	//for login
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("sanikapatil852003@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys("Sanika852003");
		Thread.sleep(2000);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		Thread.sleep(2000);
		
	//for adding "Build Your Own cheap computer"
		driver.findElement(By.xpath("//a[contains(text(),'Computers')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Desktops')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		
    //Configuration
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='52']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='54']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='57']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='qty-input']")).clear();
		driver.findElement(By.xpath("//input[@class='qty-input']")).sendKeys("3");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@data-productid='72']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		//remove
		Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
		 Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(2000);

		//logout
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
	    Thread.sleep(3000);
		System.out.println("test case is pass");
		Thread.sleep(2000);
	    }
	    else
	    {
		 System.out.println("im not in targeted webpage");
		 driver.close();
		 throw new Exception("test case is fail");
	    }
	}
	
}
