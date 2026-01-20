package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByUrl {
	public static void main(String[] args) throws Exception {
		
		String expected_url="https://demowebshop.tricentis.com/";
        ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(expected_url);
		Thread.sleep(2000);
		String actual_url= driver.getCurrentUrl();
	//for verification	
		if(expected_url.equals(actual_url)) {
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
		
	//for adding the gift card
     	driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("recipient-name")).sendKeys("Rahul");
		Thread.sleep(1000);
		driver.findElement(By.className("recipient-email")).sendKeys("Rahul@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_SenderName")).clear();
		driver.findElement(By.className("sender-name")).sendKeys("Sanika");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_SenderEmail")).clear();
		driver.findElement(By.className("sender-email")).sendKeys("Sanika@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
		Thread.sleep(9000);
		
	//for verifying the product is successfully added inside the shopping cart or not
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		WebElement product= driver.findElement(By.linkText("$25 Virtual Gift Card"));
		if(product.isDisplayed())
		{
			System.out.println("Product is displayed");
		}
		else
		{
			System.out.println("Product is not displayed");
		}
		
	//for logout	
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
		Thread.sleep(2000);
		System.out.println("testcase is pass");
		Thread.sleep(4000);
		
	    }
	    else
	    {
		System.out.println("im not in the targeted webpage");
		driver.close();
		throw new Exception("testcase is fail");
	}
}

	
}
	


