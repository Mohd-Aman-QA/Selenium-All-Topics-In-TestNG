package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A07_UploadImage {

	static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
			
			driver.get("https://demo.automationtesting.in/Register.html");
	 	 
			driver.manage().window().maximize();  
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
 
	}
	
	@Test
	public void B() {
		
		WebElement uploadimage=driver.findElement(By.id("imagesrc"));
		uploadimage.sendKeys("C:\\Users\\lenovo\\Pictures\\Camera Roll");
	}
	
	
}