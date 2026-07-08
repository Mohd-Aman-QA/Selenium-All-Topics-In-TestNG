package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A02_TextField {

	static WebDriver driver;


	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
      driver.get("https://demoqa.com/automation-practice-form");
 	 
		driver.manage().window().maximize();
	}
	
	@Test
	public void B() {
		List<WebElement> textfields =driver.findElements(By.xpath("//input[@type='text']"));
		
		int size=textfields.size();
		
		System.out.println(size);
		
		for(WebElement textfield:textfields ) {
			String text =textfield.getAccessibleName();
			
			System.out.println(text);

		}
	}
	
	@AfterClass
	public void E() {
		driver.close();
	}
}
