package Pages;

import GeneralMethods.GeneralMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P06_Purchased {
    private final WebDriver driver;
    WebDriverWait wait;
    Actions actions ;
public P06_Purchased(WebDriver driver){
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    this.actions = new Actions(driver);

}
    GeneralMethods methods = new GeneralMethods();

    //Locatore
    By placeOrder = By.xpath("/html/body/div[6]/div/div[2]/button");
    By Name = By.xpath("//input[@id='name']");
    By Country = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[2]/input");
    By City = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[3]/input");
    By CreditCard = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[4]/input");
    By Month = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[5]/input");
    By Year = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[6]/input");
    By PurchaseButton = By.xpath("/html/body/div[3]/div/div/div[3]/button[2]");
    By  MSGPurchaseConfirmation = By.xpath("/html/body/div[10]/h2");
    //Methods
    public void ClickOnPlaceOrder(){
        driver.findElement(placeOrder).click();
    }
    public void setName(String name){
        methods.waitTillButtonVisiblity(driver,Name);
        driver.findElement(Name).sendKeys(name);
    }
    public void setCountry(String country){
        driver.findElement(Country).sendKeys(country);
    }
    public void setCity(String city){
        driver.findElement(City).sendKeys(city);
    }
    public void setCreditCard(String creditCard){
        driver.findElement(CreditCard).sendKeys(creditCard);
    }
    public void setMonth(String month){
        driver.findElement(Month).sendKeys(month);
    }
    public void setYear(String year){
        driver.findElement(Year).sendKeys(year);
    }
    public void ClickOnPurchaseButton( ){
        driver.findElement(PurchaseButton).click();
    }
    public String setMSGPurchaseConfirmation(){
       return driver.findElement(MSGPurchaseConfirmation).getText();
    }
}
