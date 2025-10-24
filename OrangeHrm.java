package Locator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class OrangeHrm {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
					driver.manage().window().maximize();
					driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
                  
					Thread.sleep(3000);
				WebElement usernameTextField = driver.findElement(By.name("username"));
				usernameTextField.sendKeys("Admin");
				Thread.sleep(3000);
				WebElement passwordTextField = driver.findElement(By.name("password"));
				passwordTextField.sendKeys("admin123");
			Thread.sleep(3000);
				
   	           WebElement loginButton = driver.findElement(By.cssSelector("button[type=\"submit\"]"));
  	           loginButton.click();			
  				Thread.sleep(3000);

  	           WebElement clickOnPim = driver.findElement(By.linkText("PIM"));
  	         clickOnPim.click();
				Thread.sleep(3000);

  	         WebElement clickOnAddEmployee = driver.findElement(By.linkText("Add Employee"));
  	       clickOnAddEmployee.click();
			}
	}


