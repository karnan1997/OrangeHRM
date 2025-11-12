package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {
	WebDriver driver;
	 public Loginpage(WebDriver driver) {
         this.driver=driver;
	 }
	 
	 public void SetUsername(String username) {
         WebElement uname1=driver.findElement(By.xpath("//input[@name='username']"));
         uname1.clear();
         uname1.sendKeys(username);
	 }
	 public void setpassword(String password) {
         WebElement passw1=driver.findElement(By.xpath("//input[@name='password']"));
         passw1.clear();
         passw1.sendKeys(password);
	 }
	 public void setLogin() {
		 WebElement log1=driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']"));
	     log1.click();
	 }
	 public WebElement dashBoard() {
	        WebElement d1=driver.findElement(By.xpath("//*[@id='app']/div[1]/div[1]/header/div[1]/div[1]/span/h6"));
	        return d1; 
	    }

	    public String invCred() {
	        WebElement invalid=driver.findElement(By.xpath("//p[text()='Invalid credentials']"));
	        String inv=invalid.getText();
	        return inv;
	    }

   
	   
   }
	 
	 
