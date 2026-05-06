package AARP_Package;

import static org.junit.Assert.assertNotNull;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class testsearch {
	static WebDriver driver;

	//static String URL = "https://www.stage-aarpmedicareplans.uhc.com";
	ArrayList<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeClass
	public static void startWebDriver() {
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get(URL);

	}

	@BeforeMethod
	public void clearDriver() {
		driver.manage().deleteAllCookies();
	}
	
	 @Test
	  public void openSameUrlInMultipleTab() throws InterruptedException {
		  
		  String pageUrl = "https://www.stage-aarpmedicareplans.uhc.com/search?q1=asthma&searchloc=header";
		  this.driver.get(pageUrl);
		  
		  String currWindowHandleStr = this.driver.getWindowHandle();
		  System.out.println("Current windowhandler before create tab : " + currWindowHandleStr);
		  
		  /* Get html body webelement. */
		  WebElement bodyElement = this.driver.findElement(By.xpath("//div[@id='hl-productresults']//a"));
		 
		  /* Send Ctrl+t to create newtab. */
		  for(int i=0;i<2;i++)
		  {
			  bodyElement.sendKeys(Keys.CONTROL + "t");
			  Thread.sleep(1000);
			  System.out.println("Open a newtab.");
		  }
		  
		 
		  /* Change tab 2 's page url tp http://www.google.com */
		  bodyElement.sendKeys(Keys.CONTROL+"2");
		  this.driver.get("https://www.stage-aarpmedicareplans.uhc.com/search?q1=heart%20burn&searchloc=header");
		  Thread.sleep(3000);
		  
		  currWindowHandleStr = this.driver.getWindowHandle();
		  System.out.println("Current windowhandler after go to tab 2 : " + currWindowHandleStr);
		  
		  /* Close tab 3.*/
		  /* First need to find the body web element in currenttab. */
		  bodyElement = this.driver.findElement(By.xpath("//div[@id='hl-productresults']//a"));
		  /* Go to tab 3. */
		  bodyElement.sendKeys(Keys.CONTROL+"3");
		  this.driver.get("https://www.stage-aarpmedicareplans.uhc.com/search?q1=diabetes&searchloc=header");
		  Thread.sleep(3000);
		  /* Close currenttab. */
		  bodyElement.sendKeys(Keys.CONTROL+"w");
		  Thread.sleep(3000);
	  }
	 @AfterClass
		public static void endWebDriver() {
			driver.quit();
		}
}
