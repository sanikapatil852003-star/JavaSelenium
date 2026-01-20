package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;

import WebDriverMethods.BaseClass;

public class CreateYourOwnJewelry extends BaseClass{
	public static void main(String[] args) throws Exception {
		
		String expected_url ="https://demowebshop.tricentis.com/cart";
		preCondition();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//a[contains(text(),'Jewelry')]")).click();
		driver.findElement(By.xpath("//a[text()='Create Your Own Jewelry']")).click();
		driver.findElement(By.xpath("//option[@value='47']")).click();
		driver.findElement(By.xpath("//input[@class='textbox']")).sendKeys("50");
		driver.findElement(By.xpath("//input[@value='49']")).click();
		driver.findElement(By.xpath("//input[@value='1']")).clear();
		driver.findElement(By.xpath("//input[@value='1']")).sendKeys("2");
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
		Thread.sleep(2000);
		String actual_url= driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) {
			System.out.println("Product is Successfully added");
		}
		else {
			driver.close();
			System.out.println("Product is Not Successfully added");
		}
		Thread.sleep(1000);
		postCondition();
	}

}

//WebElement productName =
//driver.findElement(By.xpath("//a[@class='product-name']"));
//
//// Verification
//if (productName.isDisplayed()) {
//System.out.println("PASS: Create Your Own Jewelry is present in Shopping Cart");
//} else {
//System.out.println("FAIL: Product not found in Shopping Cart");
//}

//1.Open the browser 
//2.Maximize 
//3.enter 
//4.Click jwellery product 
//5.Add create your own jwellery in shopping cart 
//6.In material select silver 1mm pass some length in cm like 50 
//Choose heart in pendent section 
//Change the quantity to 2
//7.Add product in shopping cart 
//8.After adding check weather the product is successfuly added inside shopping cart or not 

