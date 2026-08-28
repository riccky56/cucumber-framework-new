package stepdefinitions;

import org.apache.logging.log4j.Logger;
import org.junit.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductsPage;
import utilities.LoggerUtils;


// Class declaration that groups the related example logic in one place.
public class ProductCartSteps {

    // Method definition that performs a specific part of the program workflow.
    private static final Logger logger = LoggerUtils.getLogger(ProductCartSteps.class);

    // Method definition that performs a specific part of the program workflow.
    private final ProductsPage productsPage = new ProductsPage(BaseTest.getDriver());
    
    private String currentProduct;

    // ==========================================
    // Navigate to Products
    // ==========================================

    @Given("User clicks Products menu")
    // Method definition that performs a specific part of the program workflow.
    public void user_clicks_products_menu() {

        logger.info("Navigating to Products page.");
        productsPage.clickProductMenu();
    }

    // ==========================================
    // Search Product
    // ==========================================

    @When("User searches product {string}")
    // Method definition that performs a specific part of the program workflow.
    public void user_searches_product(String product) {

    	currentProduct = product;
        logger.info("Searching Product : {}", product);
        productsPage.searchProduct(product);
    }

    // ==========================================
    // Add Product to Cart
    // ==========================================

    @When("User adds searched product to cart")
    // Method definition that performs a specific part of the program workflow.
    public void user_adds_searched_product_to_cart() {

    	logger.info("Adding Product to Cart : {}", currentProduct);
        productsPage.clickAddToCart(currentProduct);
    }

    // ==========================================
    // Open Cart
    // ==========================================

    @When("User clicks View Cart")
    // Method definition that performs a specific part of the program workflow.
    public void user_clicks_view_cart() {

        logger.info("Opening Cart page.");
        productsPage.clickViewCart();
    }

    // ==========================================
    // Verify Product in Cart
    // ==========================================

    @Then("Product {string} should be displayed in cart")
    // Method definition that performs a specific part of the program workflow.
    public void product_should_be_displayed_in_cart(String expectedProduct) {

        logger.info("Verifying Product in Cart.");
        // Store text data that will be processed by the program logic.
        String actualProduct = productsPage.getProductName();
        Assert.assertEquals("Incorrect product present in cart.",expectedProduct,actualProduct);
        logger.info("Product verified successfully.");
    }

    // ==========================================
    // Remove Product
    // ==========================================

    @When("User removes product from cart")
    // Method definition that performs a specific part of the program workflow.
    public void user_removes_product_from_cart() {

        logger.info("Removing Product from Cart.");
        productsPage.clickDeleteProduct();
    }

    // ==========================================
    // Verify Cart Empty
    // ==========================================

    @Then("Cart should become empty")
    // Method definition that performs a specific part of the program workflow.
    public void cart_should_become_empty() {

        logger.info("Verifying Cart is empty.");
        Assert.assertTrue("Cart is not empty.",productsPage.isCartEmpty());
                logger.info("Cart is empty.");
    }
}
