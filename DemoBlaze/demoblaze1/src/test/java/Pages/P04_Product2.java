package Pages;

import GeneralMethods.GeneralMethods;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P04_Product2 {
    private final WebDriver driver;
    WebDriverWait wait;
    Actions actions ;
    public P04_Product2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }
    GeneralMethods methods = new GeneralMethods();

    // 1- Locators
    By HomePage = By.xpath("/html/body/nav/div/div/ul/li[1]/a");
    By CategoriesLaptops2 = By.xpath("//a[text()='Laptops']");
    By Product2 =  By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div/div/h4/a");
    By AddCart2 = By.xpath("/html/body/div[5]/div/div[2]/div[2]/div/a");

    //Methods

    public void ReturnToHomePage(){
        driver.findElement(HomePage).click();
    }
    public void  ClickOnCategoriesLaptops() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            try {
                WebElement laptops = wait.until(ExpectedConditions.elementToBeClickable(CategoriesLaptops2));
                actions.moveToElement(laptops).perform();
                driver.findElement(CategoriesLaptops2).click();
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retry due to stale element...");
            }
        }
    }
    public void SelectProductNumberTwo() {
        for (int i = 0; i < 2; i++) {
            try {
                WebElement product = wait.until(ExpectedConditions.elementToBeClickable(Product2));
                actions.moveToElement(product).perform();
                Thread.sleep(2000);
                product.click();
                break;
            } catch (StaleElementReferenceException | InterruptedException e) {
                System.out.println("Retry due to stale element...");
            }
        }
    }
    public void ClickOnAddToCart2(){
        methods.waitTillButtonApperar(driver,AddCart2);
        driver.findElement(AddCart2).click();
    }
    public String alertText2 (){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }
    public void AcceptAlert2(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
}
