import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class DashboardTest extends BaseClass {
    @Test(priority =1)
    public void testDescending(){
        LoginPage lgn= new LoginPage(driver);
        lgn.enterUserName("standard_user");
        lgn.enterPassword("secret_sauce");
        lgn.loginButton();

        DashboardPage dash= new DashboardPage(driver);
        dash.clickFilter();
        dash.clickDescendingFilter();

        WebElement item= driver.findElement(By.xpath("//div[text()='Test.allTheThings() T-Shirt (Red)']"));
        String actualItem= item.getText();
        Assert.assertEquals(actualItem,"Test.allTheThings() T-Shirt (Red)");

    }

    @Test(priority = 2)
    public void testPriceFilter(){
        LoginPage lgn= new LoginPage(driver);
        lgn.enterUserName("standard_user");
        lgn.enterPassword("secret_sauce");
        lgn.loginButton();

        DashboardPage dash= new DashboardPage(driver);
        dash.clickFilter();
        dash.clickPriceFilter();

        WebElement item= driver.findElement(By.xpath("//div[text()='7.99']"));
        String actualPrice=item.getText();
        Assert.assertEquals(actualPrice,"$7.99");

    }

    }
