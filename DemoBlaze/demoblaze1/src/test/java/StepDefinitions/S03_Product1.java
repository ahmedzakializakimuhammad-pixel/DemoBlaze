package StepDefinitions;

import DataFiles.Data;
import Pages.P02_Login;
import Pages.P03_Product1;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S03_Product1 {
    P03_Product1 product1 ;
    P02_Login login ;
    @Before
    public void initialize(){
        product1 = new P03_Product1(Hooks.driver);
        login = new P02_Login(Hooks.driver);
    }
    SoftAssert softAssert = new SoftAssert();

    @Given("user log in with valid data")
    public void user_log_in_with_valid_data(){
        login.ClickOnLoginIcon();
        login.EnterUsername(Data.Username);
        login.EnterPassword(Data.Password);
        login.ClickOnLoginButton();
    }
    @When("Click on Laptops under categories on the homepage")
    public void Click_on_Laptops_under_categories_on_the_homepage() throws InterruptedException {
        product1.ClickOnCategoriesLaptops();
    }
    @And("Choose Product One")
    public void Choose_Product_One(){
        product1.SelectProductNumberOne();
    }
    @And("Click on the Add to Cart button")
    public void Click_on_the_Add_to_Cart_button(){
        product1.ClickOnAddToCart1();
    }
    @Then("the user is add product successfully")
    public void the_user_is_add_product_successfully(){
        softAssert.assertEquals(product1.alertText1(), "Product added.", "Alert text does not match");
        softAssert.assertAll();
        product1.AcceptAlert();
    }
}
