package Practice;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A05_BrokenLink {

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
	
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int size=links.size();
		System.out.println(size);
		
		for(WebElement link:links) {
		if(link.isDisplayed()) {
		/*	String text=link.getText();
			System.out.println(text);
		*/	
			String url=link.getAttribute("href");
			//System.out.println(linkurl);
			
			A05_BrokenLink.C(url);
		}
	}	
}
	
	@Test
	public static void C(String linkurl) {
			
		try {
			 URL url=new URL(linkurl);
			 HttpURLConnection urlconnection=(HttpURLConnection)url.openConnection();
			 urlconnection.setConnectTimeout(4000);
			 
			 urlconnection.connect();
			 
			 if(urlconnection.getResponseCode() >200) {
					System.out.println("link is broken"+":"+urlconnection.getResponseMessage()+":-"
			    +urlconnection.getResponseCode());
			 }
			 else {
				 System.out.println("link is valid"+":"+urlconnection.getResponseMessage()+":-"
						    +urlconnection.getResponseCode()); 
			 }
		 }
		 catch(Exception ex) {
			 
		 }
		 
		 
	}
	
}
