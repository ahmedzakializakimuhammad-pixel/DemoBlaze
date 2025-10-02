package Pages;

import GeneralMethods.GeneralMethods;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P03_Product1 {

    private final WebDriver driver;
    WebDriverWait wait;
    Actions actions ;
    public P03_Product1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }
        GeneralMethods methods = new GeneralMethods();

        // 1- Locators
        By CategoriesLaptops = By.xpath("//a[text()='Laptops']");
        By Product1 =  By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div/h4/a");
        By AddCart = By.xpath("/html/body/div[5]/div/div[2]/div[2]/div/a");


        //Methods
    public void  ClickOnCategoriesLaptops() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            try {
                WebElement laptops = wait.until(ExpectedConditions.elementToBeClickable(CategoriesLaptops));
                actions.moveToElement(laptops).perform();
                driver.findElement(CategoriesLaptops).click();
                Thread.sleep(2000);
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("Retry due to stale element...");
            }
        }
    }
    public void SelectProductNumberOne() {
        for (int i = 0; i < 2; i++) {
            try {
                WebElement laptops = wait.until(ExpectedConditions.elementToBeClickable(Product1));
                actions.moveToElement(laptops).perform();
                Thread.sleep(2000);
                laptops.click();
                break;
            } catch (StaleElementReferenceException | InterruptedException e) {
                System.out.println("Retry due to stale element...");
            }
        }
    }
    public void ClickOnAddToCart1(){
        methods.waitTillButtonApperar(driver,AddCart);
        driver.findElement(AddCart).click();
    }
    public String alertText1(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void AcceptAlert(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
}
