package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiftCardByFindElements {
	public static void main(String[] args) throws Exception {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//Click on Gift Card
		driver.findElement(By.partialLinkText("Gift")).click();
		Thread.sleep(1000);
		
		//Loop1-->Add all products 
		List<WebElement> product = driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		for(WebElement web : product) {
		    web.click();
			Thread.sleep(2000);
		}
		
        //Same information for all products
        try {
        	driver.findElement(By.className("recipient-name")).sendKeys("Rahul");
        	driver.findElement(By.className("recipient-email")).sendKeys("Rahul@gmail.com");
        	driver.findElement(By.className("sender-name")).sendKeys("Sanika");
        	driver.findElement(By.className("sender-email")).sendKeys("Sanika@gmail.com");
    		System.out.println("Test case pass");
    		
        } catch (Exception e) {
        	driver.close();
			throw new Exception("Test case fail");
            
        }
        
        WebElement quantity=driver.findElement(By.id("addtocart_2_EnteredQuantity"));
        quantity.clear();
	    quantity.sendKeys("1");
	    
	    driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
	    Thread.sleep(1000);
	    
		driver.navigate().back();
		Thread.sleep(1000);
		
		product= driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
        
		
	    Thread.sleep(3000);
		driver.close();
	}

}
