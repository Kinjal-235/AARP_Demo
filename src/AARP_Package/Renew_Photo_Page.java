package AARP_Package;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import AARP_Package.verrifystatus;
//import AARP_Package.common;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;


public class Renew_Photo_Page {

	  WebDriver driver;
	    WebElement email_invite;
	    Set Handles;
	    Set Handles_1;
	    common cm;
	    List<WebElement> icon;
	    List<String> messages = new ArrayList<String>();
		String dispMessage = "";

		String URL = "http://www.renewpositivity.com";
	   

	@BeforeTest
		
		public void setUp()throws Exception
		{
			
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\User\\Desktop\\chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");     
			driver = new ChromeDriver();	
		   //driver = new FirefoxDriver();

		   driver.manage().window().maximize();
					
			 driver.get(URL);
		}

		@Test(priority=1)
		
		public void RenewPositivity_Landing_Page() throws Exception {
		
			Then_I_click_on_Photo_Gallery_tab();
			
			Then_I_check_if_photos_are_listed_under_Photo_grid();
			
		}
		
		
		@Test(priority=2) 
		
		 // Scenario: RenewPositivity Article Library Page - check photo grid and filter
		 // @Given("^I navigate to RenewPositivity Landing Page$")
		
		public void check_photo_grid_and_filter() throws Exception {
			
			Then_I_check_View_more_Cards_buttons();
			
		    I_check_filter_section_Text_if_it_is_empty_and_then_I_click_fourth_filter();
		     
		    I_take_photo_grid_size_and_see_if_filter_is_working();
			
		}
		
		
		@Test(priority = 3)
	       // Scenario: RenewPositivity Article Library Page - check imsges and article summaries
		   
		public void check_images_and_article_summaries() throws Exception {
	      
			I_hover_over_the_photo_and_click_on_View_button();
	        check_the_image_and_share_tools_are_showing_on_hover_over_the_image();

		}
		
		
		public void Then_I_check_View_more_Cards_buttons() throws IOException, InterruptedException {
			
			System.out.println("check 'View more Cards' button");
					
	
			
			Thread.sleep(2000);
			System.out.println("ABC"); 
			
			 WebElement load = driver.findElement(By.className("page-viewport"))
		                .findElement(By.className("card-gallery"))
		                .findElements(By.className("container")).get(1)
		                .findElements(By.className("row")).get(1)
		                .findElement(By.className("load-more-btn"))
		                .findElement(By.tagName("a"));
		       // cm.Scroll_to_an_element(load);
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",load);
		        Thread.sleep(3000);
		        
		        load.click();
		        List<WebElement> articles_load = driver
		                .findElement(By.className("page-viewport"))
		                .findElement(By.className("card-gallery"))
		                .findElements(By.className("container")).get(1)
		                .findElement(By.className("row"))
		                .findElement(By.className("renew-gallery-grid"))
		                .findElements(By.className("card-gallery-image"));
		        System.out.println(articles_load.size());
		        if (articles_load.size() == ArticleSteps.total_articles) {
		            Assert.fail("View More Cards' BUTTON IS NOT WORKING");
		        }
		    }


			//@Then("^I check filter section Text if it is empty and then I click fourth filter$")
		    public void I_check_filter_section_Text_if_it_is_empty_and_then_I_click_fourth_filter() {
		        List<WebElement> filter = driver
		                .findElement(By.className("page-viewport"))
		                .findElement(By.className("card-gallery"))
		                .findElement(By.className("gallery-filters"))
		                .findElement(By.className("filters-container"))
		                .findElements(By.tagName("button"));
		        
		        
		        for (int i = 0; i < filter.size(); i++) {
		            String text = filter.get(i).findElement(By.className("label-container"))
		                    .getText();
		            
		            System.out.println(text);
		            if (text.isEmpty()) {
		                Assert.fail("FILTER TEXT IS MISSING ");
		            }
		        }
		        filter.get(3).click();
		    }

		   // @Then("^I take photo grid size and see if filter is working$")
		    public void I_take_photo_grid_size_and_see_if_filter_is_working() {
		    	
		        List<WebElement> photo_Grid = driver
		                .findElement(By.className("page-viewport"))
		                .findElement(By.className("card-gallery"))
		                .findElements(By.className("container")).get(1)
		                .findElement(By.className("row"))
		                .findElement(By.className("renew-gallery-grid"))
		                .findElements(By.className("card-gallery-image"));
		        int counter = 0;
		        for (int i = 0; i < photo_Grid.size(); i++) {
		            if (!photo_Grid.get(i).getAttribute("style")
		                    .contains("display: none")) {
		                counter++;
		            }
		        }
		        System.out.println("Counter is >> "+counter);
		        System.out.println("GRID SIZE is >> "+photo_Grid.size());
		        if (counter == photo_Grid.size()) {
		            Assert.fail("FILTER IS NOT WORKING."+" The GRID SIZE IS >> "+photo_Grid.size()+" and the counter is >> " +counter);
		        }
		    }
	public void Then_I_click_on_Photo_Gallery_tab() throws IOException {
			
		
		        WebElement PhotoGallery_Tab = driver.findElement(By.xpath(".//*[@id='main-nav']/ul/li[3]/a"));
		        System.out.println("ABC");
		        PhotoGallery_Tab.click();
		    }

	public void Then_I_check_if_photos_are_listed_under_Photo_grid () throws IOException {
			
		
					
					List<WebElement> articles_Grid = driver
			                .findElement(By.className("page-viewport"))
			                .findElement(By.className("card-gallery"))
			                .findElements(By.className("container")).get(1)
			                .findElement(By.className("row"))
			                .findElement(By.className("renew-gallery-grid"))
			                .findElements(By.className("card-gallery-image"));
			        // System.out.println(articles_Grid.size());
			        if (articles_Grid.isEmpty()) {
			        	Assert.fail("PHOTOS ARE MISSING UNDER THE PHOTO GRID" );
			        }	
			        	else {
			        		
			        		System.out.println("PHOTOS ARE PRESENT UNDER THE PHOTO GRID");
			        		
			        		
			        	}
			        
			    }
				
					
	public void I_hover_over_the_photo_and_click_on_View_button() throws InterruptedException {

		
		Thread.sleep(3000);
	    List<WebElement> articles_Grid = driver
	            .findElement(By.className("page-viewport"))
	            .findElement(By.className("card-gallery"))
	            .findElements(By.className("container")).get(1)
	            .findElement(By.className("row"))
	            .findElement(By.className("renew-gallery-grid"))
	            .findElements(By.className("paws"));
	    
	   

	    WebElement we = articles_Grid.get(1);
	    
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",we);
	    Thread.sleep(3000);
	    
	    Actions action = new Actions(driver);
	    action.moveToElement(we).perform();
	    
	   WebElement view = we.findElement(By.className("grid-item-overlay")).findElement(By.className("grid-cta"));
	    
	    view.click();
	    
	    
	}


	// @Then("^check the image and share tools are showing on hover over the image$")
	public void check_the_image_and_share_tools_are_showing_on_hover_over_the_image() throws IOException, InterruptedException{
		
		
		Thread.sleep(5000);
	    WebElement overly = driver.findElement(
	            By.className("remodal-wrapper")).findElement(
	            By.className("gallery-remodal"));
	    String href = overly
	            .findElement(By.className("gallery-remodal-image"))
	            .findElement(By.tagName("img")).getAttribute("src");
	    if (href.isEmpty()) {
	        Assert.fail("IMAGE IS MISSING IN OVERLAY");
	    } else {
	    	verifystatus httpConnection1 = new verifystatus(href);
	        int status = httpConnection1.testHttpConn();
	        if (httpConnection1.testHttpConn() != 200) {
	            Assert.fail("IMAGE IS BROKEN AND STATUS " + href + " "
	                    + status);
	        }
	    }
	    WebElement we1 = overly.findElement(
	            By.className("gallery-remodal-image")).findElement(
	            By.tagName("img"));
	    Actions action1 = new Actions(driver);
	    action1.moveToElement(we1).perform();
	    List <WebElement> icons = driver.findElement(By.id("at-image-sharing-tool")).findElement(By.className("at-image-sharing-tool-btns")).findElements(By.tagName("a"));
	    System.out.println("showing share icons on mouse over the image model " +icons.size());
	    if(icons.size() != 3 ){
	        Assert.fail("SHARE ICON IS MISSING WHEN MOUSE OVER THE IMAGE MODEL");
	    }
	}

			}


			


		
		 
	  
	  
	 
	        


