package runner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Testrunner {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
	    WebDriver driver=new ChromeDriver(options);

	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.manage().window().maximize();
	    driver.get("https://www.saucedemo.com/");
	    WebElement uname=driver.findElement(By.id("user-name"));
	    uname.sendKeys("Sample");
	    WebElement pass=driver.findElement(By.id("password"));
	    pass.sendKeys("adhi78");

	    WebElement login=driver.findElement(By.id("login-button"));
	    login.click();

	}

}
