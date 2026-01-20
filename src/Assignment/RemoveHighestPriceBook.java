package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import WebDriverMethods.BaseClass;

public class RemoveHighestPriceBook extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		login();
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
		List<WebElement> addToCart= driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for (WebElement web : addToCart) {
			web.click();
			Thread.sleep(2000);
		}
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
		Thread.sleep(2000);
		
		List<WebElement> removefromcart = driver.findElements(By.xpath("//input[@name='removefromcart']"));

		List<WebElement> price = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
	  
			double highestprice=0;
			int index=0;
			for(int i=0;i<price.size();i++) 
				{
					String priceText=price.get(i).getText();
					double price1=Double.parseDouble(priceText); //convert text to double
					
					if(price1>highestprice) 
					{
						highestprice=price1;
						index=i;
					}
						
				}
			List<WebElement> productsBefore = driver.findElements(By.xpath("//tr[@class='cart-item-row']"));
	        int countBefore = productsBefore.size();

			removefromcart.get(index).click();
			Thread.sleep(2000);
	        driver.findElement(By.name("updatecart")).click();
			Thread.sleep(2000);	
			
			List<WebElement> productsAfter =driver.findElements(By.xpath("//tr[@class='cart-item-row']"));
			int countAfter = productsAfter.size();


			if (countAfter == countBefore - 1) {
			    System.out.println("PASS: Highest price product removed successfully");
			} else {
			    System.out.println("FAIL: Product not removed");
			}
			 
			 logout();
			 postCondition();
		
	}

	}



//1.Open
//2.Maximize 
//3.Enter
//4.Login
//5.Click books products 
//6.Add all the products 
//7.After adding all the products find which having highest price then remove that product which is having highest price 
//8.After removing verify weather that highest price product successfully remove from the shopping cart 
//9.Logout 
//10.Close
