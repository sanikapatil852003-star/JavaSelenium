package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiftCard {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.className("recipient-name")).sendKeys("Rahul");
		Thread.sleep(1000);
		
		driver.findElement(By.className("recipient-email")).sendKeys("Rahul@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.className("sender-name")).sendKeys("Sanika");
		Thread.sleep(1000);
		
		driver.findElement(By.className("sender-email")).sendKeys("Sanika@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.name("removefromcart")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(3000);
		
		driver.close();
	}

}
