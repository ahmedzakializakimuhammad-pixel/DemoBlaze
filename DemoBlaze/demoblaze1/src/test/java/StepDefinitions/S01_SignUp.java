package StepDefinitions;

import DataFiles.Data;
import Pages.P01_SignUp;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S01_SignUp {
    P01_SignUp signup;
    SoftAssert softAssert = new SoftAssert();
    @Before
    public void initialize(){
        signup = new P01_SignUp(Hooks.driver);
    }
    @Given("user click on signup icon")
    public void user_click_on_signup_icon(){
        signup.ClickOnSignUpIcon();
    }
    @When("fill in the username and password in the signup form")
    public void fill_in_the_username_and_password_in_the_signup_form(){
        signup.EnterUserName(Data.Username);
        signup.EnterPassword(Data.Password);
    }
    @And("click on the signup button")
    public void click_on_the_signup_button(){
        signup.ClickOnSignButton();
    }
    @Then("the user is signup successfully")
    public void the_user_is_signup_successfully(){
        softAssert.assertEquals(signup.alertText(), "Sign up successful.", "Alert text does not match");
        softAssert.assertAll();
    }

}
