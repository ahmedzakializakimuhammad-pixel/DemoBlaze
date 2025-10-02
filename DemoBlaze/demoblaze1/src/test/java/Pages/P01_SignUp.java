package Pages;


import GeneralMethods.GeneralMethods;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class P01_SignUp {

    private final WebDriver driver;
    WebDriverWait wait;
    public P01_SignUp(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    GeneralMethods methods = new GeneralMethods();

    //1-Locators
    By SignUpIcon = By.xpath("/html/body/nav/div[1]/ul/li[8]/a");
    By Username = By.xpath("//*[@id=\"sign-username\"]");
    By Password = By.xpath("/html/body/div[2]/div/div/div[2]/form/div[2]/input");
    By SignUpButton = By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]");

    //2-Methods
    public void ClickOnSignUpIcon() {
        methods.waitTillButtonApperar(driver, SignUpIcon);
        driver.findElement(SignUpIcon).click();

    }
    public void EnterUserName(String username) {
        methods.waitTillButtonApperar(driver, Username);
        driver.findElement(Username).sendKeys(username);

    }
    public void EnterPassword(String password) {
        driver.findElement(Password).sendKeys(password);

    }
    public void ClickOnSignButton() {
        driver.findElement(SignUpButton).click();

    }
    public String alertText () {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }
    public void invalidData(String username , String password ){
        methods.waitTillButtonApperar(driver, Username);
        driver.findElement(Username).sendKeys(username);
        driver.findElement(Password).sendKeys(password);
    }
}

