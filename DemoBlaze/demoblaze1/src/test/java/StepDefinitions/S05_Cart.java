package StepDefinitions;


import DataFiles.Data;
import Pages.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S05_Cart {
    P05_Cart cart ;
    P02_Login login ;
    P03_Product1 product1 ;
    P04_Product2 product2;

    @Before
    public void initialize(){
        cart = new P05_Cart(Hooks.driver);
        login = new P02_Login(Hooks.driver);
        product1 = new P03_Product1(Hooks.driver);
        product2 = new P04_Product2(Hooks.driver);
    }
    SoftAssert softAssert = new SoftAssert();

        @Given("User logs in with valid data and selects two products to add to cart")
    public void User_logs_in_with_valid_data_and_selects_two_products_to_add_to_cart()throws InterruptedException{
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
        }
        @When("user Click on the Cart button in the Header")
    public void user_Click_on_the_Cart_button_in_the_Header(){
        cart.ClickOnCart();
        }
        @And("Verify that both products are displayed in the cart title and price")
    public void Verify_that_both_products_are_displayed_in_the_cart_title_and_price(){
            cart.printCartDetails();
        }
        @Then("Verify Both products are visible in the cart, with their respective titles and prices")
    public void Verify_Both_products_are_visible_in_the_cart_with_their_respective_titles_and_prices(){
            softAssert.assertEquals(cart.GetTitle(),"Sony vaio i5", "Incorrect price  and title for Products");
            softAssert.assertEquals(cart.GetPrice(),"790", "Incorrect price  and title for Products");
            softAssert.assertAll();
        }
        @Given("Validate that the total amount is displayed correctly for both products in the cart")
    public void Validate_that_the_total_amount_is_displayed_correctly_for_both_products_in_the_cart(){
            cart.isTotalAmountCorrect();
        }
}

