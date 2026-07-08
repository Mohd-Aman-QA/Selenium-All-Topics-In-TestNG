package Practice;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class A04_Text_Url {

static WebDriver driver;
	
	@BeforeMethod
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
      driver.get("https://www.google.com/");
 	 
		driver.manage().window().maximize();  
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@Test
	public void B() {
		
		List<WebElement> links =driver.findElements(By.tagName("a"));
		int nol=links.size();
		System.out.println(nol);
		int count=1;	
		
		Iterator<WebElement> itr=links.iterator();
		while(itr.hasNext()) {
			WebElement link=itr.next();
			if(link.isDisplayed()) {
			System.out.println(link.getText());
			
			String url=link.getAttribute("href");
			System.out.println(url);
			count++;
			}
		}
		
		System.out.println(count);
	}
	
	@AfterMethod
	public void C() {
		driver.close();
	}
}
