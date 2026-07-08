package Practice;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A15_Fluent_wait {

	static WebDriver driver;
	static FluentWait<WebDriver> wait;
		
		@BeforeClass
		public void A() {
			
			System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
		      driver=new EdgeDriver();
			
			driver.get("https://www.flipkart.com/");

			driver.manage().window().maximize();  
		
		           wait= new FluentWait<>(driver)
					.withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(3))
					.ignoring(NoSuchElementException.class);

		}
		
		@Test
		public void B() {
			WebElement sbar=driver.findElement(By.xpath("//input[@type='text']"));
			sbar.sendKeys("laptop");
		}
		
		@Test
		public void C() {
			WebElement searchButton = wait.until(new Function<WebDriver, WebElement>() {
	            public WebElement apply(WebDriver driver) {
	                WebElement element = driver.findElement(By.xpath("//button[@type='submit']"));
	                return element.isDisplayed() ? element : null;
	            }
	        }); 

	        searchButton.click();
			
		}
}
