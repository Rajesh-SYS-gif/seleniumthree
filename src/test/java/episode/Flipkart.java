package episode;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Flipkart {
	public static WebDriver driver;

	@Test(priority=1)
		public  void BrowserLaunching() {
		System.setProperty("webdriver.driver.edgedriver","C:\\Users\\rajes\\eclipse-workspace\\Rajesh1\\target\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		 String url="https://www.flipkart.com/";
		    driver.get(url);	    
		}

	public void  beforeMethod() 
		{
	System.out.println("before method");
	}

	public void  afterMethod() {
		System.out.println("after method");
	}
		@Test(priority=2)
		public void enterRedmi()
		{
		
		WebElement input  =driver.findElement(By.xpath("//input[@class='Pke_EE']"));
			input.sendKeys("redmi");
			driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();	
		}
		@Test(priority=3)
		public void chooseRedmi()
		{
			
			driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[1]")).click();	  
	    }
		@Test(priority=4)
		public void enterPincode()
		{
			
			driver.findElement(By.xpath("//div[@class='_3ZeUN+']")).click();	  
		
		}
		@Test(priority=5)
		public void menSection()
		{
			
			driver.findElement(By.xpath("(//span[@class='TSD49J'])[3]")).click();	  
		}
		
		@Test(priority=6)
		public  void closeBrowser()
		{
		driver.quit();
		}

}
