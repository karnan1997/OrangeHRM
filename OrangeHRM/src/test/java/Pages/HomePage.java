package Pages;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver driver) {
    this.driver=driver;
    }

    public void assignLeave() {
        WebElement lv=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a"));
        lv.click();
        WebElement assign=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[7]/a"));
        assign.click();
    }

    public void assignText(String nam) {
        WebElement txt=driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
        txt.sendKeys(nam);
    }

    public void lveType() {
  
        WebElement lveType = driver.findElement(By.xpath("//label[text()='Leave Type']/../following-sibling::div//div[@class='oxd-select-text-input']"));
        lveType.click();
        WebElement lveOption = driver.findElement(By.xpath("//div[@role='option']//span[text()='CAN - Personal']"));
        lveOption.click();
    }

    public void logOut() {

        WebElement log=driver.findElement(By.xpath("//img[@alt='profile picture']/following::p"));
        log.click();
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement lout=wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
        lout.click();

    }
}
