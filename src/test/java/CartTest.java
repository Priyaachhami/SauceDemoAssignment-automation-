import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
public class CartTest extends BaseClass {
    @Test
    public void cartCount(){
        LoginPage lgn= new LoginPage(driver);
        lgn.enterUserName("standard_user");
        lgn.enterPassword("secret_sauce");
        lgn.loginButton();

        DashboardPage dash= new DashboardPage(driver);
        dash.setClickItem1();
        dash.setClickItem2();
        dash.cartIconCount();

        WebElement cartItem= driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']"));
        String acutalCount=cartItem.getText();
        Assert.assertEquals(acutalCount,"2");
    }
}
