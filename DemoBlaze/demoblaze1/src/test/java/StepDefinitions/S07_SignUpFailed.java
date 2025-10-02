package StepDefinitions;

import DataFiles.Data;
import Pages.P01_SignUp;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S07_SignUpFailed {
    P01_SignUp signup;
    SoftAssert softAssert = new SoftAssert();
    @Before
    public void initialize(){
            signup = new P01_SignUp(Hooks.driver);
    }
    @Given("user click on signup icon Negative")
    public void user_click_on_signup_icon_Negative(){
        signup.ClickOnSignUpIcon();
    }
    @When("user enter an existing username and a password")
    public void user_enter_an_existing_username_and_a_password(){
        signup.invalidData(Data.Username,Data.Password);
    }
    @And("user click the Sign Up button")
    public void user_click_the_Sign_Up_button(){
        signup.ClickOnSignButton();
    }
    @Then("user should see an alert message saying This user already exist")
    public void user_should_see_an_alert_message_saying_This_user_already_exist() throws InterruptedException {
        softAssert.assertEquals(signup.alertText(), "This user already exist.", "Alert text does not match");
        softAssert.assertAll();
    }
}
