package Practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class A0_Search {

	static WebDriver driver;
	
	@BeforeClass
	public void launchbrowser() {
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
	driver.get("https://www.snapdeal.com/");
	
	driver.manage().window().maximize();
	}
	
      @Test
      public void A() {
		WebElement search =driver.findElement(By.xpath("//input[@id='search-box-input']"));
		search.sendKeys("mobiles",Keys.ENTER);
/*		
		String parentwindowhandle =driver.getWindowHandle();
		System.out.println(parentwindowhandle);

		
		WebElement powerbank=driver.findElement(By.xpath("//img[contains(@title,'22.5W Li-Polymer Power Bank')]"));
		powerbank.click();
		
		 Set<String> windowhandles=driver.getWindowHandles();
	       
	       for(String windowhandle:windowhandles) {
	    	   if(!windowhandle.equals(parentwindowhandle)) {
	    		   
	    		   driver.switchTo().window(windowhandle);  
	    	   }
	       }
	    //   driver.switchTo().window(parentwindowhandle);
	    /// 
	     */
     }

      @Test
      public void B() {
		WebElement search =driver.findElement(By.xpath("//input[@id='search-box-input']"));
		search.clear();
		search.sendKeys("shoes for men",Keys.ENTER);
		
		String window=driver.getWindowHandle();
		System.out.println(window);
     }
      
      @Test
      public void C() {
     		WebElement search =driver.findElement(By.xpath("//input[@id='search-box-input']"));
     		search.sendKeys("kurta for men",Keys.ENTER);
     		
     }

      @Test
      public void D() {
     		WebElement search =driver.findElement(By.xpath("//input[@id='search-box-input']"));
     		search.sendKeys("laptops",Keys.ENTER);
     		
     }
   
      @AfterMethod
     public void E() {
    	 WebElement home =driver.findElement(By.xpath("(//div[@class='header_wrapper']//child::div//following-sibling::a//child::img)[1]"));
    	 home.click();
    	 
	}
      @AfterClass
      public void closebrowser() {
    	  
    	  driver.quit(); 
      }
	
}
