package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private By userNameField= By.id("user-name");
    private By passwordField= By.id("password");
    private By loginButtonField= By.id("login-button");

    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    public void enterUserName(String userName){
        driver.findElement(userNameField).sendKeys(userName);
    }

    public void enterPassword(String passWord){
        driver.findElement(passwordField).sendKeys(passWord);
    }

    public void loginButton(){
        driver.findElement(loginButtonField).click();
    }

}
