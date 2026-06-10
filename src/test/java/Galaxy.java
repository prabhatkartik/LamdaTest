import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;

    public class Galaxy {
        @Test
        public void searchGalaxy() throws InterruptedException {
            String searchKeyword = ConfigReader.getProperty("galaxySearch");
            String productTitle = ConfigReader.getProperty("galaxyDescription");
            String url = ConfigReader.getProperty("url");
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();

            try {
                driver.get(url);
                driver.manage().window().maximize();
                Amazon.searchProduct(driver, searchKeyword);
                Amazon.waitForProduct(driver, productTitle);
                Amazon.addToCart(driver, productTitle);
                String price = Amazon.fetchPrice(driver, productTitle);
                System.out.println("Price: " + price);

            } finally {
                driver.quit();
            }
        }
    }

