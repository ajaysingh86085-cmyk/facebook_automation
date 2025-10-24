package Locator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
public class AutomateBigBasketApp {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    Thread.sleep(3000);
    driver.get("https://www.bigbasket.com/");
    Thread.sleep(3000);
    WebElement clickOnLogin = driver.findElement(By.cssSelector("button[color=\"darkOnyx\"]"));
    clickOnLogin.click();

	}

}
