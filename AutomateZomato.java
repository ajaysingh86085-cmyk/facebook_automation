package Locator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class AutomateZomato {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.zomato.com/ncr");
		Thread.sleep(2000);
		WebElement clickOnLogin = driver.findElement(By.cssSelector("a[class=\"sc-3o0n99-5 jqszCs\"]"));
		clickOnLogin.click();
		Thread.sleep(2000);
		WebElement clickOnMobTextField = driver.findElement(By.cssSelector("div[tabindex=\"0\"]"));
		clickOnMobTextField.click();
//		Thread.sleep(2000);
//		WebElement enterMobileNumber = driver.findElement(By.cssSelector("input[class=\"sc-60vv3c-0 gmdLhr sc-fPXMVe iHUNmi\"]"));
//		enterMobileNumber.sendKeys("8221866085");
		

	}

}
