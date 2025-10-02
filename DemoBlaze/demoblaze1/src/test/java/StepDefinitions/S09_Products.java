package StepDefinitions;

import DataFiles.Data;
import Pages.P02_Login;
import Pages.P03_Product1;
import Pages.P04_Product2;
import Pages.P05_Cart;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S09_Products {

    P03_Product1 product1;
    P04_Product2 product2;
    P02_Login login;
    P05_Cart cart ;
    SoftAssert softAssert = new SoftAssert();
    @Before
    public void initialize(){
        product1 = new P03_Product1(Hooks.driver);
        product2 = new P04_Product2(Hooks.driver);
        login = new P02_Login(Hooks.driver);
        cart = new P05_Cart(Hooks.driver);
    }
    @Given("user log in with valid data 1")
    public void user_log_in_with_valid_data_1(){
        login.ClickOnLoginIcon();
        login.EnterUsername(Data.Username);
        login.EnterPassword(Data.Password);
        login.ClickOnLoginButton();
    }
    @When("Click on Laptops under categories on the homepage 1")
    public void Click_on_Laptops_under_categories_on_the_homepage_1() throws InterruptedException {
        product1.ClickOnCategoriesLaptops();
    }
    @And("add a product to the cart")
    public void add_a_product_to_the_cart(){
        product1.SelectProductNumberOne();
        product1.ClickOnAddToCart1();
        product1.AcceptAlert();
    }
    @And("user add the same product again")
    public void user_add_the_same_product_again(){
        product1.ClickOnAddToCart1();
        product1.AcceptAlert();
    }
    @Then("The cart should show updated quantity or price correctly")
    public void The_cart_should_show_updated_quantity_or_price_correctly(){
        cart.ClickOnCart();
        cart.printCartDetails();
    }
}

