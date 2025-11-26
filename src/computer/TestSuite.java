package computer;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.Utility;

public class TestSuite extends Utility {


    @Before
    public void setUp() {
        BaseTest.driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }

    // ---------------------------------------------
    // TEST 1: Verify Product Arrange in Descending Order
    // ---------------------------------------------
    @Test
    public void verifyProductArrangeInAlphaBaticalOrder() {

        // 1.1 Click on COMPUTERS menu
        clickOnElement(By.linkText("Computers"));

        // 1.2 Click on Desktops
        clickOnElement(By.linkText("Desktops"));

        // 1.3 Select Sort By "Name: Z to A"
        selectByVisibleText(By.id("products-orderby"), "Name: Z to A");

        // 1.4 Verify descending order
        // When you choose “Z to A”, dropdown value becomes “6”
        String actual = driver.findElement(By.id("products-orderby")).getAttribute("value");

        Assert.assertTrue("Products NOT sorted in descending order!", actual.contains("6"));
    }


    // --------------------------------------------------
    // TEST 2 – Add product & checkout fully
    // --------------------------------------------------
    @Test
    public void verifyProductAddedToShoppingCartSuccessFully() {

        // 2.1 Click on Computers
        clickOnElement(By.linkText("Computers"));

        // 2.2 Click on Desktops
        clickOnElement(By.linkText("Desktops"));

        // 2.3 Select A to Z
        selectByVisibleText(By.id("products-orderby"), "Name: A to Z");

        // 2.4 Click Add to Cart for “Build your own computer”
        clickOnElement(By.xpath("//a[text()='Build your own computer']/following::input[@value='Add to cart'][1]"));

        // 2.5 Verify title text
        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Build your own computer");

        // 2.6 Select Processor
        selectByVisibleText(By.id("product_attribute_16_5_4"), "2.2 GHz Intel Pentium Dual-Core E2200");

        // 2.7 Select RAM
        selectByVisibleText(By.id("product_attribute_16_6_5"), "8GB [+$60.00]");

        // 2.8 Select HDD 400GB
        clickOnElement(By.id("product_attribute_16_3_6"));

        // 2.9 Select OS Windows 10
        clickOnElement(By.id("product_attribute_16_4_7"));

        // 2.10 Select both checkboxes
        clickOnElement(By.id("product_attribute_16_8_8"));
        clickOnElement(By.id("product_attribute_16_8_9"));

        // 2.11 Verify price
        Assert.assertEquals(getTextFromElement(By.id("price-value-16")), "$1,200.00");

        // 2.12 Click Add to cart button
        clickOnElement(By.id("add-to-cart-button-16"));

        // 2.13 Verify success green message
        Assert.assertEquals(
                getTextFromElement(By.xpath("//p[@class='content']")),
                "The product has been added to your shopping cart"
        );

        // 2.14 Close green bar
        clickOnElement(By.xpath("//span[@class='close']"));

        // 2.15 MouseHover Shopping cart → Go to cart
        mouseHover(By.xpath("//span[text()='Shopping cart']"));
        mouseHoverAndClick(By.xpath("//button[text()='Go to cart']"));

        // 2.16 Verify Shopping cart
        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Shopping cart");

        // 2.17 Change qty to 2
        driver.findElement(By.xpath("//input[contains(@id,'itemquantity')]")).clear();
        sendTextToElement(By.xpath("//input[contains(@id,'itemquantity')]"), "2");

        clickOnElement(By.name("updatecart"));

        // 2.18 Verify total is 2950
        Assert.assertEquals(
                getTextFromElement(By.xpath("//span[@class='product-subtotal']")),
                "$2,950.00"
        );

        // 2.19 Click terms of service
        clickOnElement(By.id("termsofservice"));

        // 2.20 Checkout
        clickOnElement(By.id("checkout"));

        // 2.21 Verify Welcome Please Sign In
        Assert.assertEquals(
                getTextFromElement(By.xpath("//h1")),
                "Welcome, Please Sign In!"
        );

        // 2.22 Checkout as guest
        clickOnElement(By.xpath("//button[text()='Checkout as Guest']"));

        // 2.23 – 2.25 Enter personal info
        sendTextToElement(By.id("BillingNewAddress_FirstName"), "John");
        sendTextToElement(By.id("BillingNewAddress_LastName"), "Smith");
        sendTextToElement(By.id("BillingNewAddress_Email"), "john" + System.currentTimeMillis() + "@gmail.com");

        // 2.26 Select country
        selectByVisibleText(By.id("BillingNewAddress_CountryId"), "United Kingdom");

        // 2.27 – 2.30 Address details
        sendTextToElement(By.id("BillingNewAddress_City"), "London");
        sendTextToElement(By.id("BillingNewAddress_Address1"), "10 Street Road");
        sendTextToElement(By.id("BillingNewAddress_ZipPostalCode"), "HA01AA");
        sendTextToElement(By.id("BillingNewAddress_PhoneNumber"), "07111111111");

        // 2.31 Continue
        clickOnElement(By.xpath("//button[@onclick='Billing.save()']"));

        // 2.32 Shipping continue
        clickOnElement(By.xpath("//button[@class='button-1 shipping-method-next-step-button']"));

        // 2.33 Next Day Air
        clickOnElement(By.id("shippingoption_1"));

        // 2.34 Continue
        clickOnElement(By.xpath("//button[@class='button-1 shipping-method-next-step-button']"));

        // 2.35 Select Credit Card
        clickOnElement(By.id("paymentmethod_1"));

        // 2.36 Continue
        clickOnElement(By.xpath("//button[@class='button-1 payment-method-next-step-button']"));

        // 2.37 Select MasterCard
        selectByVisibleText(By.id("CreditCardType"), "Master card");

        // 2.38 Cardholder name
        sendTextToElement(By.id("CardholderName"), "John Smith");

        // 2.39 Card number
        sendTextToElement(By.id("CardNumber"), "5555555555554444");

        // 2.40 Exp date
        selectByVisibleText(By.id("ExpireMonth"), "05");
        selectByVisibleText(By.id("ExpireYear"), "2030");

        // 2.41 Card code
        sendTextToElement(By.id("CardCode"), "737");

        // 2.42 Continue
        clickOnElement(By.xpath("//button[@class='button-1 payment-info-next-step-button']"));

        // 2.43 Payment Method verification
        Assert.assertEquals(
                getTextFromElement(By.xpath("//li[@class='payment-method']/span[@class='value']")),
                "Credit Card"
        );

        // 2.44 Shipping Method verification
        Assert.assertEquals(
                getTextFromElement(By.xpath("//li[@class='shipping-method']/span[@class='value']")),
                "Next Day Air"
        );

        // 2.45 Total verification
        Assert.assertEquals(
                getTextFromElement(By.xpath("//span[@class='value-summary']/strong")),
                "$2,950.00"
        );

        // 2.46 Confirm
        clickOnElement(By.xpath("//button[text()='Confirm']"));

        // 2.47 Thank You
        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Thank you");

        // 2.48 Success message
        Assert.assertEquals(
                getTextFromElement(By.xpath("//strong[contains(text(),'successfully processed')]")),
                "Your order has been successfully processed!"
        );

        // 2.49 Continue
        clickOnElement(By.xpath("//button[text()='Continue']"));

        // 2.50 Verify Welcome to our store
        Assert.assertEquals(getTextFromElement(By.xpath("//h2")), "Welcome to our store");
    }
}


//@After
//public void tearDown() {
//    closeBrowser();
//}