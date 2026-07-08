package Practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A16_WindowHandling {

	static WebDriver driver;

	
	@BeforeClass
	public void A() {
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
			
			driver.get("https://demo.automationtesting.in/Windows.html");

			driver.manage().window().maximize();  
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}
	
	
	@Test
	public void B() {
		
		String parentwindowhandle =driver.getWindowHandle();
		
		System.out.println(parentwindowhandle);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		WebElement button =driver.findElement(By.xpath("//button[text()='    click   ']"));
		button.click();
		
		Set<String> windowhandles=driver.getWindowHandles();
		
		for(String windowhandle:windowhandles) {
			if(!windowhandle.equals(parentwindowhandle)) {
				driver.switchTo().window(windowhandle);
			}
		}
		
		String childwindowhandle=driver.getWindowHandle();
		
		System.out.println(childwindowhandle);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		WebElement downloadbutton=driver.findElement(By.xpath("//span[text()='Downloads']"));
		downloadbutton.click();
		
		 driver.switchTo().window(parentwindowhandle);
		   
		   driver.close();
		   //  driver.quit();
	}
	
}
