package Practice;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A12_Captured_Screenshot {

static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
 	 
		driver.manage().window().maximize();  
	
	}
	
	@Test
	public void B() throws AWTException, IOException {
		
		Robot robot=new Robot();
		
		BufferedImage screenshotfulimage=robot.createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
		
		File destination=new File("C:\\Users\\lenovo\\Documents\\image\\aman.png");
		
		ImageIO.write(screenshotfulimage,"PNG", destination);
		
		System.out.println("Screenshot captured by using JAVA webdriver");
	}
}
