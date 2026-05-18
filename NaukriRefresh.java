import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NaukriRefresh {
	
	WebDriver driver;
	
	WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(30));

	
	@BeforeMethod
	void setupr() {
		
		driver = new EdgeDriver();
		
		driver.get("https://www.naukri.com/nlogin/login");
		
		driver.manage().window().maximize();
		
		
		
		
		
	}
	
	@Test
	void pagerefresh() throws InterruptedException, IOException {
		
		WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
	WebElement user = 	driver.findElement(By.xpath("//input[@placeholder='Enter Email ID / Username']"));
	w.until(ExpectedConditions.visibilityOf(user)).sendKeys("aniruddhakingaonkar@gmail.com");
		

		

Properties prop = new Properties();
FileInputStream fis = new FileInputStream("config.properties");
prop.load(fis);

String pass = prop.getProperty("password");

		
	WebElement password	=driver.findElement(By.xpath("//input[@placeholder='Enter Password']"));
	
	w.until(ExpectedConditions.visibilityOf(password)).sendKeys(pass);
		
		
		
		
		
	WebElement clicklogin = 	driver.findElement(By.xpath("//button[text()='Login']"));
	clicklogin.click();
		
		
		

WebElement view = w.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("(//div[@class='view-profile-wrapper']//a[@href='/mnjuser/profile'])[1]")
    )
);

view.click();

		
		
	WebElement editbutton = 	w.until(
		    ExpectedConditions.elementToBeClickable(
		            By.xpath("//em[text()='editOneTheme']")
		        )
		    );
	
	editbutton.click();
	

JavascriptExecutor js = (JavascriptExecutor) driver;

// scroll to half of the page height


Thread.sleep(2000);
	
	WebElement save = 	w.until(
		    ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[@id='saveBasicDetailsBtn']")
		        )
		    );
		
		save.click();
		

WebElement successTxt = w.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//span[@class='success-text']")
    )
);

String txt = successTxt.getText();

System.out.println(txt);
	
	SoftAssert softAssert = new SoftAssert();
	
	softAssert.assertEquals(txt, "Profile updated successfully");
	
	
	softAssert.assertAll();
	
}
	
		
		
		
	@AfterMethod
	void teardown() {
		driver.quit();
	}

}
