package Pages;

import GeneralMethods.GeneralMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;


public class P05_Cart {
    private final WebDriver driver;
    WebDriverWait wait;

    public P05_Cart(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    GeneralMethods methods;

    //Locators
    By Cart = By.xpath("/html/body/nav/div/div/ul/li[4]/a");
    By Title = By.xpath("//td[text()='Sony vaio i5']");
    By Price = By.xpath("//td[text()='790']");
    By ProductRows = By.xpath("/html/body/div[6]/div/div[1]/div/table/tbody/tr");
    By ProductCells = By.tagName("td");

    //Methods
    public void ClickOnCart() {
        driver.findElement(Cart).click();
    }
    public void printCartDetails() {
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(ProductRows));
        System.out.println("Cart Contents:");
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(ProductCells);
            String title = cells.get(1).getText();
            String price = cells.get(2).getText();
            System.out.println(" - " + title + ": $" + price);
        }
    }
    public String GetTitle(){
         return driver.findElement(Title).getText();
    }
    public String GetPrice(){
        return driver.findElement(Price).getText();
    }
    public double isTotalAmountCorrect() {
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(ProductRows));
        double sum = 0.0;
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(ProductCells);
            double price = Double.parseDouble(cells.get(2).getText()); // 3rd column = price
            sum += price;
        }
        System.out.println("Calculated total: " + sum);
        return sum ;
    }
}



