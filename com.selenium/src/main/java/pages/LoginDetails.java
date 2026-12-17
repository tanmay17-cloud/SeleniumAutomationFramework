package pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginDetails {
      WebDriver driver;
      WebDriverWait wait;
      
      public LoginDetails(WebDriver driver) {
    	  this.driver=driver;
    	  PageFactory.initElements(driver,this);
    	  wait = new WebDriverWait(driver,Duration.ofSeconds(20));
      }
      
      @FindBy(id = "username")
      WebElement Username;
      
      @FindBy(id = "password")
      WebElement Password;
      
      @FindBy(id = "submit")
      WebElement Submit;
      
      @FindBy(xpath = "//h1[text()='Logged In Successfully']")
      WebElement text1;
      
      @FindBy(xpath = "//strong[text()='Congratulations student. You successfully logged in!']")
      WebElement text2;
      
      @FindBy(linkText = "Log out")
      WebElement Logouts;
      
      public void getTitles() {
    	  String title = driver.getTitle();
    	  System.out.println("Title: "+title);
      }
      
      public void windowHandles() {
    	  String windowHandle = driver.getWindowHandle();
    	  System.out.println("Window Handle "+windowHandle);
      }
      
      public void getURL1() {
    	  String url1 = driver.getCurrentUrl();
    	  System.out.println("URL "+url1);
      }
      
      public void Details(String user, String pass) {
    	  wait.until(ExpectedConditions.visibilityOf(Username)).sendKeys(user);
    	  wait.until(ExpectedConditions.visibilityOf(Password)).sendKeys(pass);
    	  wait.until(ExpectedConditions.elementToBeClickable(Submit)).click();
    	  String url2 = driver.getCurrentUrl();
    	  System.out.println("URL2 "+url2);
      }
      
      public void gettexts() {
    	  wait.until(ExpectedConditions.visibilityOf(text1));
    	  System.out.println(text1.getText());
    	  wait.until(ExpectedConditions.visibilityOf(text2));
    	  System.out.println(text2.getText());
    	  wait.until(ExpectedConditions.elementToBeClickable(Logouts)).click();
      } 
      
      public void getScreenshot() throws IOException {
    	  TakesScreenshot ts = (TakesScreenshot) driver;
    	  File src = ts.getScreenshotAs(OutputType.FILE);
    	  File dest = new File("C:/Users/Tanay/eclipse-workspace/com.sel/test-output/tanmay.jpg");
    	  FileUtils.copyFile(src,dest);
    	  
      }
}
