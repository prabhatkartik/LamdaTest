import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Amazon {

    private static final String SEARCH_BOX = "twotabsearchtextbox";
    private static final String SEARCH_BUTTON = "//input[@type='submit']";

    public static void searchProduct(WebDriver driver, String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(SEARCH_BOX)));
        searchBox.sendKeys(productName);
        driver.findElement(By.xpath(SEARCH_BUTTON)).click();
    }

    public static void waitForProduct(WebDriver driver, String productTitle)
            throws InterruptedException {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        String productXpath = "//h2[contains(@aria-label,'" + productTitle + "')]";
        int attempts = 0;
        while (driver.findElements(By.xpath(productXpath)).isEmpty()
                && attempts < 20) {
            js.executeScript("window.scrollBy(0,1500)");
            Thread.sleep(2000);
            attempts++;
        }

        if (attempts == 20) {
            throw new RuntimeException(
                    "Product not found: " + productTitle);
        }
    }

    public static void addToCart(WebDriver driver, String productTitle) {

        String addToCartXpath = "//h2[contains(@aria-label,'" + productTitle + "')]" + "/ancestor::div[@data-component-type='s-search-result']" + "//button[contains(@aria-label,'Add to cart')]";
        WebElement addToCart = driver.findElement(By.xpath(addToCartXpath));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCart);
        addToCart.click();
    }

    public static String fetchPrice(WebDriver driver, String productTitle) {

        String priceXpath = "//h2[contains(@aria-label,'" + productTitle + "')]" + "/ancestor::div[@data-component-type='s-search-result']" + "//span[@class='a-price-whole']";
        String price = driver.findElement(By.xpath(priceXpath)).getText();
        return price;
    }
}