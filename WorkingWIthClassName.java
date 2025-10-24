package Locator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class WorkingWIthClassName {

	public static void main(String[] args)  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
	
	WebElement cna = driver.findElement(By.className("_6lti"));
		cna.click();
		//WebElement ab = driver.findElement(By.id("open-registration-form-button"));
	    //ab.click();
		
//		WebElement fp = driver.findElement(By.linkText("Forgotten password?"));
//		fp.click();
	    
	    
	}
}
