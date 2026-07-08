package Practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A11_Alert_with_text {

static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
 	 
		driver.manage().window().maximize();  
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	@Test
	public void B() {
		WebElement button =driver.findElement(By.xpath("(//a[@class='analystic'])[3]"));
		button.click();
	}
	
	@Test
	public void C() {
		WebElement button1 =driver.findElement(By.xpath("//button[@onclick='promptbox()']"));
		button1.click();

	}
	
	@Test
	public void D() throws InterruptedException {
		
		Alert alert=driver.switchTo().alert();
		System.out.println(alert.getText());
		
		Thread.sleep(3000);
		alert.sendKeys("Mohammad Aman");
		
		Thread.sleep(3000);
		alert.accept();
	}
}
