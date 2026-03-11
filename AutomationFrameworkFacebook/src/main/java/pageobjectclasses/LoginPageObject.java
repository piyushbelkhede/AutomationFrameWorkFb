package pageobjectclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPageObject {
	    WebDriver driver;
	    
	    
	    public void launchFbLogin() {
	    	driver.get("https://www.facebook.com/");
	    }
	
	    public LoginPageObject(WebDriver driver) {
	    	this.driver=driver; 
	    }
		
        public void doLogin(String un,String pw) {
        	//driver.get("https://www.facebook.com/");
        	
        	WebElement emailField=driver.findElement(By.cssSelector("input[name='email']"));
        	emailField.sendKeys(un);
        	
        	WebElement passField=driver.findElement(By.cssSelector("input[name='pass']"));
        	passField.sendKeys(pw);
        	
        	WebElement lgButton=driver.findElement(By.cssSelector("div[aria-label='Log in']"));
        	lgButton.click();
        }
        
        

}
