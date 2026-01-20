package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AvoidFileUpload {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		Thread.sleep(1000);
		WebElement fileupload= driver.findElement(By.xpath("//input[@type='file']"));
		fileupload.sendKeys("C:\\Users\\usr\\Desktop.docx");
	}

}
