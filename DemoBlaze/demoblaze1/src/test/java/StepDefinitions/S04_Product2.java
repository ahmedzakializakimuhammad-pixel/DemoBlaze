package StepDefinitions;

import Pages.P04_Product2;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

public class S04_Product2 {
    P04_Product2 product2;

    @Before
    public void initialize(){
        product2 = new P04_Product2(Hooks.driver);
    }
    SoftAssert softAssert = new SoftAssert();
    @Given("Click on home page")
    public void Click_on_home_pag(){
        product2.ReturnToHomePage();
    }
    @When("Click on Laptops under categories on the homepage 2")
    public void Click_on_Laptops_under_categories_on_the_homepage_2() throws InterruptedException {
        product2.ClickOnCategoriesLaptops();
    }

    @And("Choose Product Two")
    public void Choose_Product_Two(){
        product2.SelectProductNumberTwo();
    }

    @And("Click on the Add to Cart button 2")
    public void Click_on_the_Add_to_Cart_button_2(){
        product2.ClickOnAddToCart2();
    }
    @Then("the user is add product successfully 2")
    public void the_user_is_add_product_successfully_2(){
        softAssert.assertEquals(product2.alertText2(), "Product added.", "Alert text does not match");
        softAssert.assertAll();    }
}
