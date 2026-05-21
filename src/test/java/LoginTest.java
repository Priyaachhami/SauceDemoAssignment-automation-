import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {
    @Test(priority = 2)
    public void testValidLogin(){
        LoginPage lgn= new LoginPage(driver);
        lgn.enterUserName("standard_user");
        lgn.enterPassword("secret_sauce");
        lgn.loginButton();

        String titleOfPage= driver.getTitle();
        Assert.assertEquals(titleOfPage,"Swag Labs");
    }
    @Test(priority = 1)
    public  void testInvalidLogin(){
        LoginPage lgn=new LoginPage(driver);
        lgn.enterUserName("random");
        lgn.enterPassword("hello");
        lgn.loginButton();

        WebElement errorMessage= driver.findElement(By.xpath("//h3[@data-test='error']"));
        String actualMessage = errorMessage.getText();
        Assert.assertEquals(actualMessage,"Epic sadface: Username and password do not match any user in this service");
    }

}
