package AARP_Package;

import static org.testng.AssertJUnit.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC11_Learning {

	WebDriver driver;
    protected WebDriverWait wait = new WebDriverWait(driver, 90);
    protected WebElement Banner_Dashboard;
    List<String> messages = new ArrayList<String>();
    String dispMessage = null;
    protected WebElement Banner_Learning;
    WebElement Logo_Learning;
    WebElement Learning_Search;
    WebElement Search_input;
    WebElement search_button2;
    protected WebElement Banner_link;
    WebElement Bucket;
    List<WebElement> Unauth_Buck;
    WebElement list;
    String URL = "https://stage-medicare.uhc.com/?testharness=true";
    
    
	@BeforeTest
	
	public void setUp()throws Exception
	{
		//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
         
		driver = new ChromeDriver();	
	   //driver = new FirefoxDriver();

	   driver.manage().window().maximize();
				
		 driver.get(URL);
	}

	
	
	@Test(priority=1)
	public void Check_Login_Process() throws Exception
	{
		// check Page Title
		Check_Page_Title();
		
		// Sign in
		Sign_in();
		
		// click HW tab
		click_HW_tab();
							
		//check health and wellness page url
		check_health_and_wellness_page_url();
	          		           
	}
	
	
	
	
	@Test(priority=2)
	// Learning Page - Other Programs for you
	public void Learning_Page_Other_Programs_for_you() throws Exception
	{
		// Then wait for the presence of Learning body
		wait_for_the_presence_of_Learning_body_and_locate_banner();
		
		// Then check Learning Page - Other Programs for you
		check_Learning_Page_Other_Programs_For_You();
		
		// Then Final Assertion
		Final_Assertion();
	          		           
	}
	
	
	@Test(priority=3)
	// Learning Page - Show All button check - button text, font size, font family, font color, on hover, button click
	public void Learning_Page_Show_All_button_check_button_text_font_size_font_family_font_color_on_hover_button_click() throws Exception
	{
		// Then wait for the presence of Learning body
		wait_for_the_presence_of_Learning_body_and_locate_banner();
		
		// Then check Learning Page - Other Programs for you
		check_Learning_Page_Other_Programs_For_You();
		
		// Then Final Assertion
		Final_Assertion();
	          		           
	}

	 
	
	 public void Check_Page_Title() throws Exception
	 {
			
		 System.out.println("__________User is on Digital 2.0 Login Page__________");
		 System.out.println("========== Check Login Page Title ==========");
			 
			 String expectedPageTitle = "Sign In";
			 String actualPageTitle =  driver.getTitle();
			 System.out.println(actualPageTitle);
			 if (expectedPageTitle.equals(actualPageTitle))
			    {
			        System.out.println(actualPageTitle +" title is displayed on the web page.");
			    }
			 else
			    {
			        System.out.println("Verification Failed - Title should be 'Sign In' instead of " + actualPageTitle);
				}
	}
	   public void Sign_in() throws InterruptedException
		{
		
			Thread.sleep(3000);
		   System.out.println("========== Check Sign in form Heading ==========");
				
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
	       Thread.sleep(8000);
	   	//closes feedback window
			closes_feedback_window();
			}
	   	catch (Exception e) 
			{
				messages.add(" SignIn Button is Missing  " + driver.getCurrentUrl());
			}	     		
		}
	    
		public void click_HW_tab() throws InterruptedException
		{
		    try 
					{
			Thread.sleep(8000);
			
			System.out.println("========== Check Health and Wellness tab ==========");
			//WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));
			
			 WebElement Tab_hw = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"healthwellness_3\")")));
			String HW_Tab_text = Tab_hw.getText();
			if(HW_Tab_text.equals("HEALTH & WELLNESS"))
			{
			System.out.println(HW_Tab_text + " tab is Present");
			}
			else 
			{
			System.out.println("Health & Wellness tab is not Present");	
			}
			Thread.sleep(5000);
			Tab_hw.click();
			}
		  	catch (Exception e) 
					{
						messages.add("Health & Wellness tab is not Present ");
					}	
			}
		
		public void check_health_and_wellness_page_url() throws InterruptedException
		{
			 try 
				{
			Thread.sleep(3000);
			String H_W_url = driver.getCurrentUrl();
			String Expected_url = "https://stage-medicare.uhc.com/aarp/member/health-and-wellness.html";
			
			 if (Expected_url.equals(H_W_url))
			    {
			      // System.out.println("Page Redirected to Expected URL : " + H_W_url);
			       driver.navigate();
			    }
			 else
			 	{
				 System.out.println("Page Redirected to Wrong URL.");
			 	}
			 
				closes_feedback_window();
			 }
			 catch (Exception e) 
				{
					messages.add("Page Redirected to Wrong URL");
				}	
		}
		
		public void closes_feedback_window() throws Exception
	    {
	        Actions action1 = new Actions(driver);
	        action1.sendKeys(Keys.ESCAPE).build().perform();

	        try {
	            WebElement auto = new WebDriverWait(driver, 40).until(ExpectedConditions.visibilityOfElementLocated(By.id("IPEinvL")));
	            WebElement close = driver.findElement(By.id("IPEinvL")).findElement(By.tagName("map")).findElements(By.tagName("area")).get(1);
	            System.out.println("Feedback Window Found!");
	            close.click();
	            System.out.println("Feedback Window closed!");
	        } catch (Exception e) {
	            System.out.println("THE FEEDBACK WINDOW WAS NOT FOUND!!!");
	        }
	    }
		
		public void check_Learning_Page_Other_Programs_For_You()throws IOException{
	        WebElement program = driver.findElement(By.id("hl-div-threecol-body"))
	                .findElement(By.className("hw-learning-rightNav"))
	                .findElement(By.id("hw-learning-programs"))
	                .findElement(By.className("hw-programs-container"));
	        List<WebElement> list = program
	                .findElements(By.className("hw-program"));
	        for (int i = 0; i < list.size(); i++) {

	            String src = list.get(i).findElement(By.tagName("a"))
	                    .findElement(By.tagName("img")).getAttribute("src");
	            if (src.isEmpty()) {
	                messages.add("WIDGET IMAGE IS MISSING IN WIDGET- " + (i + 1));
	            }
	        }
	    } 

		 
		 //@Then("^wait for the presence of Learning body$")
		    public void wait_for_the_presence_of_Learning_body_and_locate_banner() {
		        WebElement learning_body = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-div-threecol-body")));
		    }
		 
		 
		    public void Final_Assertion() {
		        if (messages.size() > 0) {
		            for (String msg : messages) {
		                dispMessage = dispMessage + msg + "\n";
		            }
		        }
		        assertTrue(dispMessage, dispMessage == null);
		    }
		    
		    public void check_Learning_Page_Show_All_button_text_font_size_font_family_font_color_on_hover_button_click()throws IOException{
		        //commented out - 9/30/16
		        //WebElement LC = driver.findElement(By.id("hl-div-threecol-body"))
		               // .findElement(By.className("hw-learning-rightNav"))
		               // .findElement(By.id("hw-learning-centers"))
		              //  .findElement(By.className("hw-learning-topic-container"));
		        //instead changed to following:
		        WebElement LC =driver.findElement(By.id("hl-div-threecol-lc"))
		                .findElement(By.className("hw-learning-rightNav"))
		                .findElement(By.id("hw-learning-centers"))
		                .findElement(By.className("hw-topic-container"));
		        //commented out - 9/30/16
		        //WebElement button = LC.findElement(By.className("hw-learning-topic-showAll"));
		        WebElement button = LC.findElement(By.className("hw-topic-showAll"));
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

		        if(!button.getText().equals("SHOW ALL")){
		            messages.add("BUTTON TEXT-'SHOW ALL' IS MISSING IN LC BLOCK " +button.getText());
		        }

		        String fontsize = button.getCssValue("font-size");
		        if (!fontsize.equals("18px")) {
		            messages.add("FONT SIZE SHOULD BE '18px' FOR BUTTON TEXT N ACTUAL IS: "
		                    + fontsize);
		        }
		        String fontfamily = button.getCssValue("font-family");
		        if (!fontfamily.equals("UHCSansSemiBold")) {
		            messages.add("FONT FAMILY SHOULD BE 'UHCSansSemiBold' FOR BUTTON TEXT N ACTUAL IS: "
		                    + fontfamily);
		        }
		        String fontcolor = button.getCssValue("color");
		        if (!fontcolor.equals("rgba(68, 68, 68, 1)")) {
		            messages.add("FONT COLOR SHOULD BE '#444' FOR BUTTON TEXT N ACTUAL IS: "
		                    + fontcolor);
		        }

		        // CHECK ON HOVER - REVERSE COLORS
		        Actions action = new Actions(driver);
		        WebElement we = button;
		        action.moveToElement(we).perform();
		        String value = we.getCssValue("background-color");
		        System.out.println("On hovering -  color :"
		                + value);
		        if (!value.equals("rgba(28, 68, 153, 1)")) {
		            messages.add("'SHOW ALL' ELEMENT COLOR HAS NOT CHANGED ON HOVERING OVER THE BUTTON"
		                    + value);
		        }
		        // ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
		        button.click();
		        String winHandleBefore = driver.getWindowHandle();
		        for (String winHandle : driver.getWindowHandles()) {
		            driver.switchTo().window(winHandle);
		        }
		        String title = driver.getCurrentUrl();
		        System.out.println(title);
		        if (!title.contains("health-centers")) {
		            messages.add("'SHOW ALL' BUTTON SHOULD BE LINKED TO HEALTH-CENTERS DIRECTORY PAGE");
		        }
		        driver.close();
		        driver.switchTo().window(winHandleBefore);
		    }
}
