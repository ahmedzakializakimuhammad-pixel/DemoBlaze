package StepDefinitions;

import DataFiles.Data;
import Pages.P02_Login;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S02_Login {
    P02_Login login;
    SoftAssert softAssert = new SoftAssert();
    @Before
    public void initialize(){
    login = new P02_Login(Hooks.driver);

    }
    @Given("user click on log in icon")
    public void user_click_on_log_in_icon(){
        login.ClickOnLoginIcon();
    }
    @When("fill in the username and password in the log in form")
    public void fill_in_the_username_and_password_in_the_log_in_form(){
        login.EnterUsername(Data.Username);
        login.EnterPassword(Data.Password);
    }
    @And("click on the log in button")
    public void click_on_the_log_in_button(){
        login.ClickOnLoginButton();
    }
    @Then("the user is log in successfully")
    public void the_user_is_log_in_successfully() throws InterruptedException {
        softAssert.assertEquals(login.GetUserName(),"Welcome fsdfsdfswerwedf","username is wrong");
        softAssert.assertAll();
    }

}
