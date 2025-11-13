package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Login')]")
    WebElement loginLink;

    @FindBy(xpath = "(//input[@class='_2IX_2- VJZDxU' or @type='text'])[2]")
    WebElement emailField;

    @FindBy(xpath = "//input[@type='password']")
    WebElement passwordField;
    @FindBy(xpath = "//button[text()='Request OTP']")
    WebElement otp;
    
    @FindBy(xpath = "//input[@class='Pke_EE']")
    WebElement searchbox;
    
    
  
    
    
    
    @FindBy(xpath = "(//button[@type='submit'])[2]")
    WebElement loginButton;

    @FindBy(xpath = "//button[contains(text(),'✕')]")
    WebElement closePopup;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void loginclick() {
    	loginLink.click();
    }
    public void otpclick() throws InterruptedException {
    	otp.click();
    	Thread.sleep(15000);
    }
    public void login(String email) throws InterruptedException {
       
    	emailField.sendKeys(email);    
  
            System.out.println("Login button clicked successfully");

    }
    public void searchPoduct(String pro) {
    	searchbox.click();
    	searchbox.sendKeys(pro);
    }

  

   

	
}
