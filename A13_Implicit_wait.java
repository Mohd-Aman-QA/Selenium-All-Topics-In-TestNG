package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A13_Implicit_wait {

static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
		driver.get("https://www.amazon.com/");

		driver.manage().window().maximize();  
	
	}
	
	@Test
	public void B() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement searchbar=driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("mobile");
		
		WebElement submit=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		submit.click();
	}
}
