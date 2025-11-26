package electronics;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.Utility;

public class ElectronicsTest extends Utility {
    String baseUrl = "https://demowebshop.tricentis.com/";
    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    @After
    public void tearDown() {
        closeBrowser();
    }

    // ------------------ TEST 1 --------------------

    @Test
    public void verifyUserShouldNavigateToCellPhonesPageSuccessfully() {

        mouseHover(By.linkText("Electronics"));
        mouseHover(By.linkText("Cell phones"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Cell phones");
    }

    // ------------------ TEST 2 --------------------

    @Test
    public void verifyThatTheProductAddedSuccessfullyAndPlaceOrderSuccessfully() throws InterruptedException {

        mouseHover(By.linkText("Electronics"));
        mouseHover(By.linkText("Cell phones"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Cell phones");

        selectByVisibleText(By.id("products-viewmode"), "List");

        clickOnElement(By.linkText("Smartphone"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Smartphone");
        Assert.assertEquals(getTextFromElement(By.xpath("//span[@class='price-value-20']")), "$100.00");

            WebElement qty = driver.findElement(By.id("addtocart_20_EnteredQuantity"));
        qty.clear();
        qty.sendKeys("2");

        clickOnElement(By.id("add-to-cart-button-20"));

        Assert.assertTrue(getTextFromElement(By.xpath("//p[@class='content']"))
                .contains("The product has been added to your shopping cart"));

        clickOnElement(By.xpath("//span[@class='close']"));

        mouseHover(By.xpath("//span[text()='Shopping cart']"));
        mouseHover(By.xpath("//button[text()='Go to cart']"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Shopping cart");

        Assert.assertEquals(driver.findElement(By.xpath("//input[@class='qty-input']")).getAttribute("value"), "2");

        Assert.assertEquals(getTextFromElement(By.xpath("//span[@class='product-subtotal']")), "$200.00");

        clickOnElement(By.id("termsofservice"));
        clickOnElement(By.id("checkout"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Welcome, Please Sign In!");

        clickOnElement(By.linkText("Register"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Register");

        clickOnElement(By.id("gender-male"));
         selectByVisibleText(By.id("FirstName"), "Mark");
         selectByVisibleText(By.id("LastName"), "Henry");
         selectByVisibleText(By.id("Email"), "mark" + System.currentTimeMillis() + "@mail.com");
         sendTextToElement(By.id("Password"), "test1234");
         selectByVisibleText(By.id("ConfirmPassword"), "test1234");

        clickOnElement(By.id("register-button"));

        Assert.assertEquals(getTextFromElement(By.xpath("//div[@class='result']")), "Your registration completed");

        clickOnElement(By.linkText("Continue"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Shopping cart");

        clickOnElement(By.id("termsofservice"));
        clickOnElement(By.id("checkout"));

        selectByVisibleText(By.id("BillingNewAddress_CountryId"), "United Kingdom");
        selectByVisibleText(By.id("BillingNewAddress_City"), "London");
        selectByVisibleText(By.id("BillingNewAddress_Address1"), "221B Baker Street");
        selectByVisibleText(By.id("BillingNewAddress_ZipPostalCode"), "NW16XE");
        selectByVisibleText(By.id("BillingNewAddress_PhoneNumber"), "07700000000");

        clickOnElement(By.xpath("//input[@onclick='Billing.save()']"));
        clickOnElement(By.xpath("//input[@onclick='ShippingMethod.save()']"));

        clickOnElement(By.id("shippingoption_2"));
        clickOnElement(By.xpath("//input[@class='button-1 shipping-method-next-step-button']"));

        clickOnElement(By.id("paymentmethod_1"));
        clickOnElement(By.xpath("//input[@class='button-1 payment-method-next-step-button']"));

        selectByVisibleText(By.id("CreditCardType"), "Visa");
        sendTextToElement(By.id("CardholderName"), "Mark Henry");
        selectByVisibleText(By.id("CardNumber"), "4111111111111111");
        selectByVisibleText(By.id("ExpireMonth"), "12");
        selectByVisibleText(By.id("ExpireYear"), "2030");
        selectByVisibleText(By.id("CardCode"), "123");

        clickOnElement(By.xpath("//input[@class='button-1 payment-info-next-step-button']"));

        Assert.assertEquals(getTextFromElement(By.xpath("//span[text()='Credit Card']")), "Credit Card");
        Assert.assertEquals(getTextFromElement(By.xpath("//span[text()='2nd Day Air']")), "2nd Day Air");
        Assert.assertEquals(getTextFromElement(By.xpath("//span[@class='product-subtotal']")), "$200.00");

        clickOnElement(By.xpath("//input[@class='button-1 confirm-order-next-step-button']"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Thank You");

        Assert.assertEquals(getTextFromElement(By.xpath("//strong")),
                "Your order has been successfully processed!");

        clickOnElement(By.xpath("//input[@class='button-1 order-completed-continue-button']"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'Welcome to our store')]")),
                "Welcome to our store");

        clickOnElement(By.linkText("Log out"));

        Assert.assertEquals(driver.getCurrentUrl(), "https://demowebshop.tricentis.com/");
    }
}
