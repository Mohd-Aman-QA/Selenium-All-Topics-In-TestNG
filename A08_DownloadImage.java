package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A08_DownloadImage {

	static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
		driver.get("https://demo.automationtesting.in/Register.html");
 	 
		driver.manage().window().maximize();  
		
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	@Test
	public void B() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		
		WebElement image=driver.findElement(By.xpath("//img[@id='imagetrgt']"));
		String imgurl=image.getAttribute("src");
		System.out.println(imgurl);
		
		String wgetcommond="cmd/c C:\\Users\\lenovo\\Documents\\image\\wget file\\wget (1).exe -P "
				+ "C:\\Users\\lenovo\\Documents\\image\\photo.png --no-check-certificate "+imgurl;
		System.out.println(wgetcommond);
		
		
		try {
			Process exec= Runtime.getRuntime().exec(wgetcommond);
			
			int exitvalue=exec.waitFor();
			
			System.out.println("Execution Time"+exitvalue);
		}
		catch(Exception ex) {
			System.out.println("Exception occured :"+ex);
		}
		
	}
}
