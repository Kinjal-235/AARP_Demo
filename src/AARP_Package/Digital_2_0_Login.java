package AARP_Package;

import org.testng.annotations.Test;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;





public class Digital_2_0_Login {

	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	WebDriver driver;
	
	@BeforeTest
	
	public void setUp()throws Exception{
		//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
         
		driver = new ChromeDriver();	
		//driver = new FirefoxDriver();

		driver.manage().window().maximize();
				
		driver.get("https://stage-medicare.uhc.com/?testharness=true");
	}
	
	@Test(priority=1)
	public void Check_Page_Title() throws Exception{
		
		System.out.println("========== Check Page Logo ==========");
		 String expectedPageTitle = "Sign In";
		 String actualPageTitle =  driver.getTitle();
		 System.out.println(actualPageTitle);
		 if (expectedPageTitle.equals(actualPageTitle))
		    {
		        System.out.println("Verification Successful - "+ actualPageTitle +" title is displayed on the web page.");
		    }
		 else
		    {
		        System.out.println("Verification Failed - Title should be 'Sign In' instead of " + actualPageTitle);
			}
	}
	@Test(priority=2)
	public void Check_logo_and_page_header() throws Exception
	{
		Thread.sleep(3000);
		System.out.println("========== Check Page Logo ==========");
		WebElement Page_logo = driver.findElement(By.xpath(".//div[@class='logo-container']/div/div/img"));
		String Logo_src = Page_logo.getAttribute("src");
		if (Logo_src.isEmpty())
		{			
		System.out.println("Logo is not displayed on login page");
		}
		else
		{
		System.out.println("Current logo src link : " + Logo_src );
		}
		
		Thread.sleep(3000);
		System.out.println("========== Check Page Heading ==========");
		WebElement Page_heading = driver.findElement(By.xpath(".//h1[@class=\"h4 margin-none\"]"));
		String heading_text = Page_heading.getText();
		
		if(heading_text != null)
		{
			System.out.println("Successful : Login page header is Displaying : " + heading_text);	
		}
		else
		{
			System.out.println("Fail : Login page header is not Displaying. ");	
		}	
	}

	@Test(priority=3)
	public void check_sign_in() throws InterruptedException
	{
	
		Thread.sleep(3000);
		
		System.out.println("========== Check Sign in form Heading ==========");
		WebElement Form_heading = driver.findElement(By.xpath(".//h2[@id=\"accessYourAcct\"]"));
		String Form_heading_text = Form_heading.getText();
		
		if(Form_heading_text != null)
		{
		System.out.println("Successful : Sign in form header is Displaying : " + Form_heading_text);
		}
		else 
		{
			System.out.println("Fail : Sign in form header is not Displaying.");	
		}
		
			
	   Thread.sleep(3000);
	 
	   System.out.println("Login Process Start");
	   WebElement Username = driver.findElement(By.id("username"));	
	   Username.clear();
	   Username.sendKeys("q1_aarp_feb448");

       WebElement Password = driver.findElement(By.id("password"));
       Password.clear();
       Password.sendKeys("Password@1");
       
      // WebElement SignInButton = driver.findElement(By.id("sign-in-btn"));
       
       
 
       try 
		{
   	   WebElement SignInButton = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-in-btn")));
       String Signin_button = SignInButton.getText();
       if(Signin_button.equals("SIGN IN"))
       {
       System.out.println("Button text is :"+ Signin_button);
       }
       else 
       {
       System.out.println("Button text should be 'SIGN IN' instead of :"+ Signin_button);
       }
       Thread.sleep(3000);
       SignInButton.click();
       Thread.sleep(5000);
		}
   	catch (Exception e) 
		{
			messages.add(" SignIn Button is Missing  " + driver.getCurrentUrl());
		}

          
       
     		          		           
	}
	
	@Test(priority=4)
	public void check_home_page() throws InterruptedException
	{
		Thread.sleep(8000);
		
		System.out.println("========== User is Successfully Login ==========");
		System.out.println("========== Check Health and Wellness tab ==========");
		WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));
		String HW_Tab_text = Tab_hw.getText();
		if(HW_Tab_text.equals("HEALTH & WELLNESS"))
		{
		System.out.println(HW_Tab_text + " tab is Present");
		}
		else 
		{
		System.out.println("Health & Wellness tab is not Present");	
		}
			
		Tab_hw.click();
		
	}
	
	@Test(priority=5)
	public void check_health_and_wellness_page_url() throws InterruptedException
	{
		Thread.sleep(3000);
		String H_W_url = driver.getCurrentUrl();
		String Expected_url = "https://stage-medicare.uhc.com/aarp/member/health-and-wellness.html";
		
		 if (Expected_url.equals(H_W_url))
		    {
		       System.out.println("Page Redirected to Currect URL : " + H_W_url);
		    }
		 else
		 	{
			 System.out.println("Page Redirected to Wrong URL.");
		 	}
	}
	
	@AfterTest
	public void close()
	{
	    /*driver.close();*/
	}
	

}
