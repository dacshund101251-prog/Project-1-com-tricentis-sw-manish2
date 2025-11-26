package browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {

        public static WebDriver driver;

        public  String browser = "Chrome";

        public void openBrowser(String baseUrl){
            if (browser.equalsIgnoreCase("chrome")){
                driver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")){
                driver = new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("edge")){
                driver = new EdgeDriver();
            } else {
                System.out.println("Wrong Browser Name");
            }
            driver.get(baseUrl);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        }

        public void closeBrowser(){
            driver.quit();
        }
    }


