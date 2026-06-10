import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Iphone {

    @Test
    public void searchIphone() throws Exception {

        String searchKeyword = ConfigReader.getProperty("iphoneSearch");
        String productTitle = ConfigReader.getProperty("iphoneDescription");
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