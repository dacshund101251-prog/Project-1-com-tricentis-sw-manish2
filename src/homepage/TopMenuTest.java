package homepage;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TopMenuTest {
    public class MenuPage {

        WebDriver driver;

        public MenuPage(WebDriver driver) {
            this.driver = driver;
        }

        // 1.1 Create method selectMenu()
        public void selectMenu(String menu) {
            // 1.2 Click on whatever menu name is passed
            driver.findElement(By.linkText(menu)).click();
        }

        @Test
        public void verifyPageNavigation() {
            // Click the menu
            selectMenu("Users");

            // Expected URL after clicking "Users"
            String expectedUrl = "https://demowebshop.tricentis.com/";

            Assert.assertEquals(driver.getCurrentUrl(), expectedUrl,
                    "Navigation to Users page failed!");
        }
    }
}



