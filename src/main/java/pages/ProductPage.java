package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class ProductPage {
	WebDriver driver;
    WebDriverWait wait;

    By addToCartBtn = By.xpath("//button[contains(text(),'ADD TO CART') or contains(text(),'Add to cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void switchToProductWindow() {
    	Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();
        String parent = it.next();
        String child = null;

        
        for (int i = 0; i < 5; i++) {
            handles = driver.getWindowHandles();
            if (handles.size() > 1) break;
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }

        
        if (handles.size() > 1) {
            it = handles.iterator();
            parent = it.next();
            child = it.next();
            driver.switchTo().window(child);
            System.out.println("Switched to product tab");
        } else {
      
            System.out.println("No new tab found. Continuing in current window.");
        }
    }

    public void addToCart() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            
            js.executeScript("window.scrollBy(0, 500);");

            
            By addToCartBtn = By.xpath("//button[contains(.,'Add to cart') or contains(.,'ADD TO CART')]");
            By buyNowBtn = By.xpath("//button[contains(.,'BUY NOW') or contains(.,'Buy Now')]");

            try {
                WebElement addBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn));
                js.executeScript("arguments[0].scrollIntoView(true);", addBtn);
                addBtn.click();
                System.out.println("Product successfully added to cart.");
            } catch (TimeoutException e) {
               
                WebElement buyBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(buyNowBtn));
                js.executeScript("arguments[0].scrollIntoView(true);", buyBtn);
                buyBtn.click();
                System.out.println("'Add to cart' not found, clicked 'Buy Now' instead.");
            }
        } catch (Exception e) {
            System.out.println(" Failed to add product to cart: " + e.getMessage());
        }
}
}
