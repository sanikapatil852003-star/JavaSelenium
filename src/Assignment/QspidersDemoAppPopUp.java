package Assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspidersDemoAppPopUp {
	public static void main(String[] args) throws InterruptedException {
		
		String product1="https://demoapps.qspiders.com/ui/browser/product/1";
		String product2="https://demoapps.qspiders.com/ui/browser/product/2";
		String product3="https://demoapps.qspiders.com/ui/browser/product/3";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Explore more']")).click();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Thread.sleep(2000);
		
		String parent = driver.getWindowHandle();
		Set<String> childs= driver.getWindowHandles();
		System.out.println(childs);
		for (String str : childs) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			
			if(product1.equals(actual_url)) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				WebElement product = driver.findElement(By.xpath("//h1[text()='Luxury Watch']"));
				String text = product.getText();
				System.out.println("Product1 Name is:"+text);
				WebElement price = driver.findElement(By.xpath("//p[text()='$10,000']"));
				String text1= price.getText();
				System.out.println("Product1 Price is:"+text1);
				Thread.sleep(1000);
				
			}
			else if(product2.equals(actual_url)) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				WebElement product = driver.findElement(By.xpath("//h1[text()='High-Performance Laptop']"));
				String text = product.getText();
				System.out.println("Product2 Name is:"+text);
				WebElement price = driver.findElement(By.xpath("//p[text()='$2,500']"));
				String text1= price.getText();
				System.out.println("Product2 Price is:"+text1);
				Thread.sleep(1000);
					
			}
			else if(product3.equals(actual_url)) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				WebElement product = driver.findElement(By.xpath("//h1[text()='High-End Mobile Phone']"));
				String text = product.getText();
				System.out.println("Product3 Name is:"+text);
				WebElement price = driver.findElement(By.xpath("//p[text()='$2,500']"));
				String text1= price.getText();
				System.out.println("Product3 Price is:"+text1);
				Thread.sleep(1000);
				
			}
		}
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		driver.close();
	}
}