package StepDefinitions;

import DataFiles.Data;
import Pages.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class S06_Purchase {
    P06_Purchased purchased ;
    P05_Cart cart ;
    P02_Login login ;
    P03_Product1 product1 ;
    P04_Product2 product2;
    SoftAssert softAssert = new SoftAssert();
    Data data;
    @Before
    public void initialize(){
        purchased = new P06_Purchased(Hooks.driver);
        cart = new P05_Cart(Hooks.driver);
        login = new P02_Login(Hooks.driver);
        product1 = new P03_Product1(Hooks.driver);
        product2 = new P04_Product2(Hooks.driver);
    }
    @Given("User logs in with valid data and selects two products to add to the cart and click on cart")
    public void User_logs_in_with_valid_data_and_selects_two_products_to_add_to_the_cart_and_click_on_cart() throws InterruptedException {
        login.ClickOnLoginIcon();
        login.EnterUsername(Data.Username);
        login.EnterPassword(Data.Password);
        login.ClickOnLoginButton();
        product1.ClickOnCategoriesLaptops();
        product1.SelectProductNumberOne();
        product1.ClickOnAddToCart1();
        product1.AcceptAlert();
        product2.ReturnToHomePage();
        product2.ClickOnCategoriesLaptops();
        product2.SelectProductNumberTwo();
        product2.ClickOnAddToCart2();
        product2.AcceptAlert2();
        cart.ClickOnCart();

    }
    @When("The user click on place order")
    public void The_user_click_on_place_order(){
        purchased.ClickOnPlaceOrder();
    }
    @And("User fills in the valid information and clicks on the Purchase button")
    public void User_fills_in_the_valid_information_and_clicks_on_the_Purchase_button(){
        purchased.setName(Data.Name);
        purchased.setCountry(Data.Country);
        purchased.setCity(Data.City);
        purchased.setCreditCard(Data.CreditCard);
        purchased.setMonth(Data.Month);
        purchased.setYear(Data.Year);
        purchased.ClickOnPurchaseButton();
    }
    @Then("The User has purchased successfully")
    public void The_User_has_purchased_successfully(){
        softAssert.assertEquals(purchased.setMSGPurchaseConfirmation(),"Thank you for your purchase!","wrong message");
        softAssert.assertAll();
    }
}
