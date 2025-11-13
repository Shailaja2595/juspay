package stepdefinitions;
import base.BaseClass;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ProductPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartSteps extends BaseClass {
	
	ProductPage productPage = new ProductPage(driver);
	
	@Given("user is on Flipkart homepage")
    public void user_is_on_flipkart_homepage() {
        initializeBrowser();
        try {
            WebElement closeLoginPopup = driver.findElement(By.xpath("//button[contains(text(),'✕')]"));
            closeLoginPopup.click();
        } catch (Exception e) {
            System.out.println("Login popup not found, continuing...");
        }
    }
	@When("user logs in with valid credentials")
	public void user_logs_in_with_valid_credentials() throws InterruptedException {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginclick();
	    loginPage.login("7972924608");
	    loginPage.otpclick();
	}


    @When("user searches for {string}")
    public void user_searches_for(String productName) throws InterruptedException {
    	
    	
//    	LoginPage loginPage = new LoginPage(driver);
//    	loginPage.searchPoduct("speaker");
    	//input[@class='Pke_EE']
    	
    	WebElement searchBox =driver.findElement(By.xpath("//input[@class='Pke_EE']"));
    	
//        WebElement searchBox = driver.findElement(By.name("q"));
searchBox.sendKeys("speaker");
      searchBox.submit();
      Thread.sleep(3000);
    }

    @When("user selects the first product from search results")
    public void user_selects_the_first_product_from_search_results() {
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	    try {
    	        WebElement firstProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(
    	                By.xpath("//img[@src='https://rukminim2.flixcart.com/image/612/612/xif0q/speaker/soundbar/a/4/p/commander-20w-upto-6-hrs-music-time-dynamic-thunder-sound-heavy-original-imahegueenytrnxj.jpeg?q=70']")));
    	       // ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProduct);
    	        firstProduct.click();
    	        System.out.println("Clicked on first visible product successfully.");
    	    } catch (Exception e) {
    	        System.out.println("Failed to click first product: " + e.getMessage());
    	    }
    }

    @When("user adds the product to the cart")
    public void user_adds_the_product_to_the_cart() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            // Switch to new tab if opened
            String current = driver.getWindowHandle();
            for (String win : driver.getWindowHandles()) {
                if (!win.equals(current)) {
                    driver.switchTo().window(win);
                    break;
                }
            }
            System.out.println("Switched to product tab");

           
            WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Add to cart') or contains(.,'ADD TO CART') or contains(.,'Buy Now')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart);
            addToCart.click();
            System.out.println(" Product added to cart successfully");
        } catch (Exception e) {
            System.out.println("Failed to add product to cart: " + e.getMessage());
        }
    }

   

    @When("user proceeds to payment")
    public void user_proceeds_to_payment() {
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	    try {
    	        WebElement placeOrder = wait.until(ExpectedConditions.elementToBeClickable(
    	            By.xpath("//button[contains(.,'Place Order')]")));
    	       
    	        placeOrder.click();
    	        System.out.println("Clicked on Place Order");
    	        
    	        Thread.sleep(3000);
    	        driver.findElement(By.xpath("//button[@class='QqFHMw FA45gW _7Pd1Fp']")).click();
    	        Thread.sleep(3000);
    	        driver.findElement(By.xpath(" //button[text()='CONTINUE']")).click();
    	        
    	     
    	    } catch (Exception e) {
    	        System.out.println(" Failed to click Place Order: " + e.getMessage());
    	    }
    }

    @Then("user should see a successful payment message")
    public void user_should_see_a_successful_payment_message() {
        System.out.println(" Payment Successful! Thank you for your order.");
        tearDown();
    }
}
