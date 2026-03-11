package testscript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageobjectclasses.LoginPageObject;

public class BaseTest {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		LoginPageObject lpo=new LoginPageObject(driver);
		lpo.launchFbLogin();
		lpo.doLogin("piyush@gmail.com","Piyush@11111");
		
		
		
		
		
		
		/*
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); driver.get(
		 * ); driver.manage().window().maximize();
		 * driver.findElement(By.cssSelector("input[name='email']")).sendKeys(
		 * "prateek@gmail.com");
		 * driver.findElement(By.cssSelector("input[name='pass']")).sendKeys(
		 * "Prateek@111");
		 * driver.findElement(By.cssSelector("div[aria-label='Log in']")).click();
		 * //driver.close();
		 */	}

}
