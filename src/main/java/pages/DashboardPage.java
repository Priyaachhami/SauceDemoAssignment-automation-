package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;
    private By filter= By.xpath("//select[@class='product_sort_container']");
    private  By descendingFilter= By.xpath("//option[text()='Name (Z to A)']");
    private  By priceFilter=By.xpath("//option[text()='Price (low to high)']");
    private By clickItem1=By.xpath("//button[@id='add-to-cart-sauce-labs-backpack' and text()='Add to cart']");
    private By clickItem2=By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light' and text()='Add to cart']");
    private By cartIcon=By.xpath("//a[@data-test='shopping-cart-link']");

    public DashboardPage(WebDriver driver){
        this.driver=driver;
    }
    public void clickFilter(){
        driver.findElement(filter).click();
    }

    public void clickDescendingFilter(){
        driver.findElement(descendingFilter).click();
    }

    public void clickPriceFilter(){
        driver.findElement(priceFilter).click();
    }

    public void setClickItem1(){
        driver.findElement(clickItem1).click();
    }

    public void setClickItem2() {
        driver.findElement(clickItem2).click();
    }

    public void  cartIconCount(){
        driver.findElement(cartIcon).getText();
        driver.findElement(cartIcon).click();
    }
}
