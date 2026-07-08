package Practice;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A06_BrokenImage {

	static WebDriver driver;
	
		@BeforeClass
		public void A() {
			
			System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
		      driver=new EdgeDriver();
			
	      driver.get("https://demoqa.com/broken");
	 	 
			driver.manage().window().maximize();  
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
		}
		
		@Test
		public void B() {
		
			List<WebElement> images =driver.findElements(By.tagName("img"));
			int size =images.size();
			System.out.println(size);
			
			for(WebElement image:images ) {
				String url=image.getAttribute("src");
				//System.out.println(url);
				 
				 A06_BrokenImage.C(url);
				 
				 boolean imagedisplay=(boolean)((JavascriptExecutor) driver).executeScript
("return(typeof arguments[0].naturalWidth !=\"undefinded\")&& arguments[0].naturalWidth>0",image);
									
					if(imagedisplay) {
					System.out.println("image is ok");
				}
		 		  else {
					System.out.println("image is corrupted");
					}
					
			}
		}
		
		@Test
		public static void C(String imageurl) {
			try {
				 URL url=new URL(imageurl);
				 HttpURLConnection httpurlconnection=(HttpURLConnection)url.openConnection();
				 
				 httpurlconnection.setReadTimeout(4000);
				 httpurlconnection.connect();
				 
				 if(httpurlconnection.getResponseCode() >=400) {
					 System.out.println("image is broken :"+httpurlconnection.getResponseMessage()+" :"
					 +httpurlconnection.getResponseCode()+":-"+imageurl);
				 }
				 else {
					 System.out.println("image is valid :"+httpurlconnection.getResponseMessage()+" :"
					 +httpurlconnection.getResponseCode()+":-"+imageurl);
				 }
				 
			 }
			 catch(Exception ex) {
				 
			 }
			
		}
	}
		

