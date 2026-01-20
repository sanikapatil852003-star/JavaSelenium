package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByUsingFindElements {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver  driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		List<WebElement> product = driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		for(WebElement web : product) {
			web.click();
			Thread.sleep(2000);
		}
		driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
		Thread.sleep(2000);
		List<WebElement> price = driver.findElements(By.xpath("//td[@class='unit-price nobr']"));
		List<WebElement> removeProduct = driver.findElements(By.xpath("//td[@class='remove-from-cart']"));
		
        double highestPrice = 0;
        int indexOfHighest = 0;

        for (int i = 0; i < price.size(); i++) {
            String priceText = price.get(i).getText();
            double price1 = Double.parseDouble(priceText);

            if (price1 > highestPrice) {
                highestPrice = price1;
                indexOfHighest = i;
            }
        }
        removeProduct.get(indexOfHighest).click();
        Thread.sleep(1000);
        driver.findElement(By.name("updatecart")).click();
        Thread.sleep(2000);
        driver.close();
		
	}


}
