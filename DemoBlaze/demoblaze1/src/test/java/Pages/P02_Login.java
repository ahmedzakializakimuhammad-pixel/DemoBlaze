package Pages;

import GeneralMethods.GeneralMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P02_Login {
    private final WebDriver driver ;

    public  P02_Login (WebDriver driver){
        this.driver = driver ;
    }

    GeneralMethods methods = new GeneralMethods();

    //1-Locators
    By LoginIcon = By.xpath("/html/body/nav/div[1]/ul/li[5]/a");
    By Username = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[1]/input");
    By Password = By.xpath("/html/body/div[3]/div/div/div[2]/form/div[2]/input");
    By LoginButton = By.xpath("/html/body/div[3]/div/div/div[3]/button[2]");
    By UsernameAssertion = By.xpath("/html/body/nav/div[1]/ul/li[7]/a");

    //2-Methods
    public void ClickOnLoginIcon(){
        driver.findElement(LoginIcon).click();
    }
    public void EnterUsername(String username){
        methods.waitTillButtonApperar(driver, Username);
        driver.findElement(Username).sendKeys(username);
    }
    public void EnterPassword(String password){
        driver.findElement(Password).sendKeys(password);

    }
    public void ClickOnLoginButton(){
        driver.findElement(LoginButton).click();

    }
    public String GetUserName() throws InterruptedException {
        Thread.sleep(2000);
       return driver.findElement(UsernameAssertion).getText();

    }
}

