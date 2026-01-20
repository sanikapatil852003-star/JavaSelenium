
package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BuildCheapComputer {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Computers')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),' Desktops')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='65']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='91']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='58']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@class='qty-input']")).clear();
		driver.findElement(By.xpath("//input[@class='qty-input']")).sendKeys("2");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@data-productid='72']")).click();
		Thread.sleep(9000);
		
		driver.findElement(By.xpath("//span[text(),'Shopping cart']")).click();
		Thread.sleep(2000);
		
		driver.close();

	}

}
