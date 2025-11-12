package Testcases;
import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import Base.TestBase;
import Pages.HomePage;
import Pages.Loginpage;
import Utility.ExcelUtility;


public class LoginTest extends TestBase {
    Loginpage obj;
    HomePage hobj;

    @BeforeClass
     public void objinit() {
        obj=new Loginpage(driver);
        hobj=new HomePage(driver);
    }

    @Test
    public void tc01() throws IOException {
        obj.SetUsername(ExcelUtility.readExcel(0, 0));
        obj.setpassword(ExcelUtility.readExcel(0, 1));       
        obj.setLogin();
        WebElement d=obj.dashBoard();
        Assert.assertTrue(d.isDisplayed());
    }

    @Test
    public void tc02() {
        hobj.assignLeave();
        hobj.assignText("Karnan");
        hobj.lveType();
        hobj.logOut();
    }

    @Test
    public void tc03() throws IOException {
        obj.SetUsername(ExcelUtility.readExcel(1, 0));
        obj.setpassword(ExcelUtility.readExcel(1, 1));
        obj.setLogin();
        String s=obj.invCred();
        Assert.assertEquals(s,"Invalid credentials");
    }
}



