package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	
	protected WebDriver driver ;
	
	@BeforeClass
	public  void setup() {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
	}
 
	
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
