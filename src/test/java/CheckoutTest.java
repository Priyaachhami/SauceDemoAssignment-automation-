import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.DashboardPage;
import pages.LoginPage;
@Test
public class CheckoutTest extends BaseClass {
    public void testCheckout(){
        LoginPage lgn= new LoginPage(driver);
        lgn.enterUserName("standard_user");
        lgn.enterPassword("secret_sauce");
        lgn.loginButton();

        DashboardPage dash= new DashboardPage(driver);
        dash.setClickItem1();
        dash.setClickItem2();
        dash.cartIconCount();

        CheckoutPage check=new CheckoutPage(driver);
        check.setCheckoutButton();
        check.setFirstName("Ram");
        check.setLastName("kc");
        check.setZipCode("22");
        check.setContinueButton();
        check.setFinishButton();

        WebElement thankyouText= driver.findElement(By.xpath("//h2[text()='Thank you for your order!']"));
        String actualText=thankyouText.getText();
        Assert.assertEquals(actualText,"Thank you for your order!");

    }
}
