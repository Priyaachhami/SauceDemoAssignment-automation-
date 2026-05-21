package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private WebDriver driver;
    private By checkoutButton=By.id("checkout");
    private By firstName= By.id("first-name");
    private By lastName=By.id("last-name");
    private By zipCode=By.id("postal-code");
    private By continueButton= By.id("continue");
    private By finishButton= By.id("finish");
    private By textMessage= By.xpath("//h2[text()='Thank you for your order!']");



    public CheckoutPage(WebDriver driver){
        this.driver=driver;
    }

    public void setCheckoutButton(){
        driver.findElement(checkoutButton).click();
    }

    public void setFirstName(String fName){
        driver.findElement(firstName).sendKeys(fName);
    }

    public void setLastName(String lName) {
        driver.findElement(lastName).sendKeys(lName);
    }

    public void setZipCode(String zCode){
        driver.findElement(zipCode).sendKeys(zCode);
    }

    public void setContinueButton(){
        driver.findElement(continueButton).click();
    }

    public  void setFinishButton(){
        driver.findElement(finishButton).click();
    }
}
