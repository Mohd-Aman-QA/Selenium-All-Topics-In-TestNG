package Practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A17_WindowHandling_by_RobotClass {

static WebDriver driver;

	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
			
			driver.get("https://demo.automationtesting.in/Windows.html");

			driver.manage().window().maximize();  
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

			 String parentwindowhandle =driver.getWindowHandle();
				
				System.out.println(parentwindowhandle);
				System.out.println(driver.getTitle());
				System.out.println(driver.getCurrentUrl());

				WebElement button =driver.findElement(By.xpath("(//a[@class='analystic'])[2]"));
				button.click();
				
				 WebElement clickbutton =driver.findElement(By.xpath("(//button)[3]"));
			       clickbutton.click();
				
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
				
	}
	

	@Test
	public void B() throws AWTException {
         Robot robot=new Robot();
		 
		 robot.keyPress(KeyEvent.VK_ALT);
		 robot.keyRelease(KeyEvent.VK_ALT);
		 robot.keyPress(KeyEvent.VK_TAB);
		 robot.keyRelease(KeyEvent.VK_TAB);

		 robot.mousePress(KeyEvent.BUTTON1_DOWN_MASK);
		 robot.mouseRelease(KeyEvent.BUTTON1_DOWN_MASK);

	}
	
}
