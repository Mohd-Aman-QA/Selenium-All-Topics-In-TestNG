package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A14_Explicit_wait {

static WebDriver driver;
static WebDriverWait wait;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();  
	
	   wait=new WebDriverWait(driver,Duration.ofSeconds(10));

	}

	@Test
	public void B() {
		WebElement sbar=driver.findElement(By.xpath("//input[@type='text']"));
		sbar.sendKeys("mobile");	
	}
	
	@Test
	public void C() {
		WebElement button=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		button.click();
	}
}
