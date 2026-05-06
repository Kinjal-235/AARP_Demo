package AARP_Package;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import AARP_Package.verifystatus;
import AARP_Package.common;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Created by mpannu on 6/5/2016.
 */
public class Renew_Positivity_Landing_Page {


	   // protected WebDriver driver = Basic.driver; //Basic is Base class
	    WebDriver driver;
	    WebElement email_invite;
	    Set Handles;
	    Set Handles_1;
	    common cm;
	    List<WebElement> icon;
	   // String URL = "http://stage.renewpositivity.com/";
	   String URL = "http://renewpositivity.com/";
	/*	@BeforeTest
	   // @Given("^I navigate to RenewPositivity Landing Page$")
	    public void I_navigate_to_RenewPositivity_Landing_Page() {
	        cm=new common();
	        driver.navigate().to("http://stage.renewpositivity.com/");
	    }

		*/
		
		
@BeforeTest
		
		public void setUp()throws Exception
		{
			//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
			//System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
			
			System.setProperty("webdriver.chrome.driver", "F:\\Automation_Talix\\AARP_demo\\chromedriver.exe");
	         
			driver = new ChromeDriver();	
		   //driver = new FirefoxDriver();

		   driver.manage().window().maximize();
					
			 driver.get(URL);
		}
		@Test(priority=1)
		// @Then("^I check Renew logo$")
	    public void I_check_Renew_logo() {
	       // WebElement logo = driver.findElement(By.className("logo"));

	        WebElement logo = driver.findElement(By.xpath("//a[@class='logo renew']"));
	        
	        // driver.findElement(By.xpath("//div[@class='widget-wrapper']/div[@class='widget-column']/div[@class='widget']/div[@class='button secondary']/a"));
	        
	        
	        String logo_image = logo.getCssValue("background-image");
	        AssertJUnit.assertFalse("SOMETHING WRONG WITH LOGO IMAGE", !logo_image.contains("/Renew_logo-01.svg"));
	    }
		@Test(priority=2)
	   // @And("^I check tab navigation$")
	    public void I_check_tab_navigation() throws IOException {
	        List<WebElement> Tab = driver.findElement(By.id("main-nav"))
	                .findElement(By.className("main-nav-list"))
	                .findElements(By.tagName("li"));
	        for (int j = 1; j < Tab.size(); j++) {
	            String href = Tab.get(j).findElement(By.tagName("a"))
	                    .getAttribute("href");
	            if (href.isEmpty()) {
	                AssertJUnit.fail("TAB IS NOT CLICKABLE AND TAB NAME IS "
	                        + Tab.get(j).getText());
	            } else {
	                verifystatus httpConnection1 = new verifystatus(href);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() == 302
	                        || httpConnection1.testHttpConn() == 301) {
	                    System.out.println("TABLINK IS REDIRECTED " + href);
	                } else if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("TAB LINK IS BROKEN AND STATUS " + href
	                            + " " + status);
	                }
	            }
	        }
	    }
		//@Test(priority=3)
	  //  @Then("^I check the hero image block$")
	    public void I_check_the_hero_image_block()throws IOException {
	        WebElement hero = driver.findElement(By.className("page-viewport"))
	                .findElement(By.className("hero"))
	                .findElement(By.id("heroContainer"));
	        String src = hero.findElement(By.className("heroInnerContainer"))
	                .findElement(By.tagName("img")).getAttribute("src");
	        System.out.println(src);
	        if (src.isEmpty()) {
	           AssertJUnit.fail("HERO IMAGE IS MISSING");
	        }
	        String heromsg = hero.findElement(By.className("row"))
	                .findElement(By.className("heroContent"))
	                .findElement(By.className("heroMsg"))
	                .findElement(By.tagName("h2")).getText();
	        System.out.println(heromsg);
	        
	        
	        if (heromsg.isEmpty()) {
	            AssertJUnit.fail("HERO MESSAGE IS EMPTY IN HERO IMAGE BLOCK");
	        }
	        WebElement HeroCTA = hero.findElement(By.className("row"))
	                .findElement(By.className("heroContent"))
	                .findElement(By.className("hero-cta"))
	                .findElement(By.className("button"))
	                .findElement(By.tagName("a"));
	        if (HeroCTA.getText().isEmpty()) {
	            AssertJUnit.fail("CTA TEXT IS MISSING UNDER THE HERO IMAGE BLOCK ");
	        }
	        if (HeroCTA.getAttribute("href").isEmpty()) {
	            AssertJUnit.fail("CTA LINK IS NOT CLICKABLE");
	        } else {
	            verifystatus httpConnection1 = new verifystatus(
	                    HeroCTA.getAttribute("href"));
	            int status = httpConnection1.testHttpConn();
	            if (httpConnection1.testHttpConn() == 302
	                    || httpConnection1.testHttpConn() == 301) {
	                System.out.println("CTA LINK IS REDIRECTED "
	                        + HeroCTA.getAttribute("href"));
	            } else if (httpConnection1.testHttpConn() != 200) {
	                AssertJUnit.fail("CTA LINK IS BROKEN AND STATUS "
	                       + HeroCTA.getAttribute("href") + " " + status);
	            }
	        }
	    }

		//@Test(priority=4)
	   // @Then("^I scroll down to InviteFriends section and click on it$")
	     public void I_scroll_down_to_InviteFriends_section_and_click_on_it() {
	     /*   WebElement Invite = driver
	                .findElement(By.className("page-viewport"))
	                .findElement(By.className("send-positivity"))
	              //  .findElement(By.className("happyContainer"))
	                .findElement(By.className("container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("widget-wrapper"))
	                .findElement(By.className("widget"))
	                .findElement(By.className("button"))
	                .findElement(By.tagName("a"));*/
	        
		//	WebElement Invite = driver.findElement(By.xpath("//html//section[@id='getPositivity']//div[@class='widget-wrapper']/div[@class='widget-column']/div[@class='widget']/div[@class='button secondary']/a")); 
			WebElement Invite = driver.findElement(By.xpath("//div[@class='widget-wrapper']/div[@class='widget-column']/div[@class='widget']/div[@class='button secondary']/a"));
			
			System.out.println(Invite);
	        //common cm = new common();
	       // cm.Scroll_to_an_element(Invite);
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	    	executor.executeScript("arguments[0].click();", Invite);
	       // Invite.click();
	    }
		
	   // @And("^switch to frame 1 which is an Email overlay$")
	    public void switch_to_frame_1_which_is_an_Email_overlay() throws InterruptedException {
			Thread.sleep(5000);
	        driver.switchTo().frame(1);
	    }
	  //  @Then("^I verify presence of 'Send Email' button$")
	    public void I_verify_presence_of_Send_Email_button() {
	        email_invite = driver.findElement(By.tagName("form"))
	                .findElement(By.id("ate-send"))
	                .findElement(By.className("ate-send-inner"))
	                .findElement(By.className("btn-blue"));
	    }
	 //   @Then("^I type in my address in 'To' field and in 'From' field and click 'Send Email' button$")
	    public void I_type_in_my_address_in_To_field_and_in_From_field_and_click_Send_Email_button() {
	        driver.findElement(By.xpath("//*[@id='em-f']")).sendKeys(
	                "manmeet@talix.com");
	        driver.findElement(By.xpath("//*[@id='em-e']")).sendKeys(
	                "manmeet@talix.com");
	        email_invite.click();
	    }

	 //   @Then("^I just close overlay because I know that Captcha is displaying$")
	    public void I_just_close_overlay_because_I_know_that_Captcha_is_displaying() {
	        System.out.println("CLOSING THE EMAIL OVERLAY AS CAPTCHA IS SHOWING ");
	        driver.switchTo().defaultContent();
	        WebElement clos = driver.findElement(By.id("at3winheader"))
	                .findElement(By.id("at3winheaderclose"));
	        clos.click();
	    }

	 //   @Then("^I go to FIRST share icon and I click on it$")
	    public void I_go_to_FIRST_share_icon_and_I_click_on_it() throws  InterruptedException{
	        Thread.sleep(3000);
	        icon = driver
	                .findElements(By.xpath("//*[local-name()='svg' and namespace-uri()='http://www.w3.org/2000/svg']"));
	        icon.get(0).click();
	    }
	 //   @Then("^I switch to the second window that pops up after clicking on FIRST share icon$")
	    public void I_switch_to_the_second_window_that_pops_up_after_clicking_on_FIRST_share_icon() {
	        Handles = driver.getWindowHandles();
	        driver.switchTo().window((String) Handles.toArray()[1]);
	    }
	 //   @And("^I wait for few seconds to get title of the new window and verify that it is Facebook$")
	    public void I_wait_for_few_seconds_to_get_title_of_the_new_window_and_verify_that_it_is_Facebook() throws InterruptedException{
	        //Thread.sleep(3000);
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	        System.out.println("CHECK SHARE ICON " + driver.getTitle());
	        AssertJUnit.assertTrue("SHARE ICON WE CLICKED ON IS NOT FACEBOOK", driver.getTitle().equals("Facebook"));
	    }
	 //   @Then("^I type in email and password in the new popped up window in the email and password text boxes and click on Login button$")
	    public void I_type_in_email_and_password_in_the_new_popped_up_window_in_the_email_and_password_text_boxes_and_click_on_Login_button()throws InterruptedException{
	        driver.findElement(By.xpath("//*[@id='email']")).sendKeys(
	                "manmeet@talix.com");
	        driver.findElement(By.xpath("//*[@id='pass']")).sendKeys(
	                "Manmeet19");
	        driver.findElement(By.xpath("//*[@id='u_0_2']")).click();
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	        //Thread.sleep(5000);
	    }

	  //  @Then("^I click on 'Post to Facebook' button and switch to original window$")
	    public void I_click_on_Post_to_Facebook_button_and_switch_to_original_window()throws InterruptedException {
	        //commented on 9/30/16
	        //driver.findElement(By.xpath("//*[@id='u_0_1l']")).click();
	        //instaed used following
	        //Stopped working, so changing - 1/4/2017
	        WebElement PostOnFacebook =driver.findElement(By.xpath(".//button[@name='__CONFIRM__']"));
	        //WebElement PostOnFacebook =driver.findElement(By.className("at-icon-wrapper")).findElement(By.tagName("svg"));
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	        driver.switchTo().window((String) Handles.toArray()[0]);
	        // Thread.sleep(5000);
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	    }

	//    @Then("^I click on SECOND share icon$")
	    public void I_click_on_SECOND_share_icon() throws  InterruptedException{
	        icon.get(1).click();
	    }
	  //  @Then("^I switch to the second window that pops up after clicking on the SECOND share icon$")
	    public void I_switch_to_the_second_window_that_pops_up_after_clicking_on_the_SECOND_share_icon() {
	        Handles_1 = driver.getWindowHandles();
	        driver.switchTo().window((String) Handles_1.toArray()[2]);
	    }
	  //  @And("^I wait for few seconds to get title of the new window and verify that it is Twitter")
	    public void I_wait_for_few_seconds_to_get_title_of_the_new_window_and_verify_that_it_is_Twitter() throws InterruptedException{
	        //Thread.sleep(3000);
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	        System.out.println("CHECK SHARE ICON >> " + driver.getTitle());
	        AssertJUnit.assertTrue("SHARE ICON WE CLICKED ON IS NOT FACEBOOK", driver.getTitle().equals("Share a link on Twitter"));
	    }

	  //  @Then("^I switch back to original window$")
	    public void I__switch_back_to_original_window()throws InterruptedException {
	         driver.close();
	        //driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	        driver.switchTo().window((String) Handles_1.toArray()[0]);
	        // Thread.sleep(5000);
	        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	    }
	  @Test(priority=4)
	    //@Then("^I scroll down to check 'Ways to brighten your day' section$")
	    public void I_scroll_down_to_check_Ways_to_brighten_your_day_section() throws IOException{
	        List<WebElement> get = driver
	                .findElement(By.className("page-viewport"))
	                .findElement(By.id("getPositivity"))
	                .findElement(By.className("container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("widget-wrapper"))
	                .findElements(By.className("widget-column"));
	        for (WebElement Img : get) {
	            //cm.Scroll_to_an_element(Img);
	        	
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						Img);
	            WebElement icon = Img.findElement(By.className("widget"))
	                    .findElement(By.className("top"))
	                    .findElement(By.className("icon"));
	            /*
	            if (!icon.getCssValue("background-image").contains(
	                    "Positive-read.png")
	                    && !icon.getCssValue("background-image").contains(
	                    "icon3.png")
	                    && !icon.getCssValue("background-image").contains(
	                    "Share-Positive.png")) {
	                    */
	            if (!icon.getCssValue("background-image").contains(
	                    "article-library.svg")
	                    && !icon.getCssValue("background-image").contains(
	                    "photo-gallery.svg")
	                    && !icon.getCssValue("background-image").contains(
	                    "listen-music.svg")) {
	                AssertJUnit.fail("IMAGE ICON IS MISSING ON THE 'Happiness for yu and your friends' SECTION AND SHOWING WRONG IMAGE ICON "
	                        + icon.getCssValue("background-image"));
	            }
	            if (Img.findElement(By.className("widget"))
	                    .findElement(By.className("contentContainer"))
	                    .findElement(By.tagName("h3")).getText().isEmpty()
	                    || Img.findElement(By.className("widget"))
	                    .findElement(By.className("contentContainer"))
	                    .findElement(By.tagName("p")).getText()
	                    .isEmpty()) {
	                AssertJUnit.fail("CONTENT IS MISSING ON THE 'Ways to brighten your day' SECTION ");
	            }
	            String CTA = Img.findElement(By.className("button"))
	                    .findElement(By.tagName("a")).getText();
	            if (CTA.isEmpty()) {
	                AssertJUnit.fail("CTA TEXT IS MISSING UNDER THE 'Ways to brighten your day' BLOCK ");
	            }
	            String href = Img.findElement(By.className("button"))
	                    .findElement(By.tagName("a")).getAttribute("href");
	            if (href.isEmpty()) {
	                AssertJUnit.fail("CTA LINK IS NOT CLICKABLE FROM 'Ways to brighten your day' SECTION AND LINK NUMBER IS "
	                         + href);
	            } else {
	                verifystatus httpConnection1 = new verifystatus(href);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() == 302
	                        || httpConnection1.testHttpConn() == 301) {
	                    System.out.println("CTA LINK IS REDIRECTED " + href);
	                } else if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("CTA LINK IS BROKEN AND STATUS " + href
	                             + " " + status);
	                }
	            }
	        }
	    }
	  @Test(priority=5)
	 //   @Then("^I scroll down to check 'Take action with positivity tools' section$")
	    public void I_scroll_down_to_check_Take_action_with_positivity_tools_section() throws  IOException{
	        List<WebElement> track = driver
	                .findElement(By.className("page-viewport"))
	                .findElement(By.id("trackPositivity"))
	                .findElement(By.className("container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("widget-wrapper"))
	                .findElements(By.className("widget-column"));
	        for (WebElement Img : track) {
	           // cm.Scroll_to_an_element(Img);
	            
	        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
	        			Img);
	            WebElement icon = Img.findElement(By.className("widget"))
	                    .findElement(By.className("top"))
	                    .findElement(By.className("icon"));
	            /*
	            if (!icon.getCssValue("background-image").contains(
	                    "Happiness-action-plan.png")
	                    && !icon.getCssValue("background-image").contains(
	                    "icon4.png")) {
	                Assert.fail("IMAGE ICON IS MISSING ON THE 'Stay positive with these fun activities.' SECTION AND SHOWING WRONG IMAGE ICON "
	                        + icon.getCssValue("background-image"));
	                        */
	            if (!icon.getCssValue("background-image").contains(
	                    "brain-games.svg")
	                    && !icon.getCssValue("background-image").contains(
	                    "coloring-pages.svg")
	                    && !icon.getCssValue("background-image").contains(
	                    "inspiration-happiness.svg")) {
	                AssertJUnit.fail("IMAGE ICON IS MISSING ON THE 'Stay positive with these fun activities.' SECTION AND SHOWING WRONG IMAGE ICON ");
	            }
	            if (Img.findElement(By.className("widget"))
	                    .findElement(By.className("contentContainer"))
	                    .findElement(By.tagName("h3")).getText().isEmpty()
	                    || Img.findElement(By.className("widget"))
	                    .findElement(By.className("contentContainer"))
	                    .findElement(By.tagName("p")).getText()
	                    .isEmpty()) {
	                AssertJUnit.fail("CONTENT IS MISSING ON THE 'Take action with positivity tools.' SECTION ");
	            }
	            String CTA = Img.findElement(By.className("button"))
	                    .findElement(By.tagName("a")).getText();
	            if (CTA.isEmpty()) {
	                AssertJUnit.fail("CTA TEXT IS MISSING UNDER THE 'Take action with positivity tools.' BLOCK ");
	            }
	            String href = Img.findElement(By.className("button"))
	                    .findElement(By.tagName("a")).getAttribute("href");
	            if (href.isEmpty()) {
	                AssertJUnit.fail("CTA LINK IS NOT CLICKABLE FROM 'Take action with positivity tools.' SECTION AND LINK NUMBER IS "
	                        + href);
	            } else {
	                verifystatus httpConnection1 = new verifystatus(href);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() == 302
	                        || httpConnection1.testHttpConn() == 301) {
	                    System.out.println("CTA LINK IS REDIRECTED " + href);
	                } else if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("CTA LINK IS BROKEN AND STATUS " + href
	                            + " " + status);
	                }
	            }
	        }
	    }
	  @Test(priority=6)
	  //  @Then("^I scroll down to check 'Explore articles' section$")
	    public void I_scroll_down_to_check_Explore_articles_section()throws IOException{
	        List<WebElement> Img = driver
	                .findElement(By.className("page-viewport"))
	                .findElement(By.id("sampleContent"))
	                .findElement(By.className("container"))
	                .findElement(By.className("row"))
	                .findElement(By.className("sample-grid"))
	                .findElements(By.className("sample-grid-item"));
	        for (int i = 0; i < Img.size(); i++) {
	            try {
	                WebElement img = Img.get(i).findElement(By.tagName("img"));

		        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
		        			img);
	               // cm.Scroll_to_an_element(img);
	                if (img.getAttribute("src").isEmpty()) {
	                    AssertJUnit.fail("IMAGE IS BROKEN UNDER THE 'Explore articles' SECTION");
	                } else {
	                    verifystatus httpConnection1 = new verifystatus(
	                            img.getAttribute("src"));
	                    int status = httpConnection1.testHttpConn();
	                    if (httpConnection1.testHttpConn() != 200) {
	                        AssertJUnit.fail("IMAGE LINK IS BROKEN AND STATUS "
	                                 + img.getAttribute("src") + " " + status);
	                    }
	                }
	            } catch (Exception e) {
	                WebElement img = Img.get(i)
	                        .findElement(By.className("article-grid-item"))
	                        .findElement(By.className("item-image"))
	                        .findElement(By.tagName("img"));
	                if (img.getAttribute("src").isEmpty()) {
	                    AssertJUnit.fail("IMAGE IS BROKEN UNDER THE 'Explore articles' SECTION");
	                } else {
	                    verifystatus httpConnection1 = new verifystatus(
	                            img.getAttribute("src"));
	                    int status = httpConnection1.testHttpConn();
	                    if (httpConnection1.testHttpConn() != 200) {
	                        AssertJUnit.fail("IMAGE LINK IS BROKEN AND STATUS "
	                                + img.getAttribute("src") + " " + status);
	                    }
	                }
	                String href = Img.get(i)
	                        .findElement(By.className("item-button"))
	                        .findElement(By.className("button"))
	                        .findElement(By.tagName("a")).getAttribute("href");
	                if (href.isEmpty()) {
	                    AssertJUnit.fail("CTA LINK IS NOT CLICKABLE FROM 'Explore articles' SECTION AND LINK IS "
	                             + href);
	                } else {
	                    verifystatus httpConnection1 = new verifystatus(href);
	                    int status = httpConnection1.testHttpConn();
	                    if (httpConnection1.testHttpConn() == 302
	                            || httpConnection1.testHttpConn() == 301) {
	                        System.out
	                                .println("CTA LINK IS REDIRECTED " + href);
	                    } else if (httpConnection1.testHttpConn() != 200) {
	                        AssertJUnit.fail("CTA LINK IS BROKEN AND STATUS "
	                                 + href + " " + status);
	                    }
	                }
	                WebElement Text = Img.get(i)
	                        .findElement(By.className("item-content-wrapper"))
	                        .findElement(By.className("item-content"));
	                if (Text.findElement(By.tagName("div")).getText().isEmpty()
	                        || Text.findElement(By.tagName("p")).getText()
	                        .isEmpty()
	                        || Text.findElement(By.tagName("h2")).getText()
	                        .isEmpty()) {
	                    AssertJUnit.fail("DATE OR CONTENT MISSING UNDER FROM 'Explore articles' SECTION");
	                }
	            }
	        }
	    }

	  @Test(priority=7)
	 //   @Then("^I scroll down to some image from 'Explore articles' section and click on it$")
	    public void I_scroll_down_to_some_image_from_Explore_articles_section_and_click_on_it() throws IOException, InterruptedException {
	        List<WebElement> Img = driver
	                .findElement(By.className("page-viewport"))
	                .findElement(By.id("sampleContent"))
	                .findElement(By.className("container"))
	                .findElement(By.className("row"))
	                .findElement(By.className("sample-grid"))
	                .findElements(By.className("sample-grid-item"));
	        //Random r = new Random();
	        //int Low = 1;
	        //int High = Img.size()-2;
	        //int Rndm = r.nextInt(High - Low) + Low;
	        //cm.Scroll_to_an_element(Img.get(Rndm)); //may will need to remove
	        Thread.sleep(7000);
	        WebElement imgpath = driver.findElement(By.xpath(".//div[@class='item-button']/div[@class='button secondary']/a"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",imgpath);
	        Thread.sleep(3000);
	        imgpath.click();
	        System.out.println(driver.getCurrentUrl());
	        /*
	        Img.get(1)
	                .findElement(By.className("item-button"))
	                .findElement(By.className("button"))
	                .findElement(By.tagName("a")).click();
	        System.out.println(driver.getCurrentUrl());
	        */
	    }

	  @Test(priority=8)
	//    @Then("^check article image and image status$")
	    public void  check_article_image_and_image_status() throws IOException {
	        WebElement img = driver.findElement(By.className("page-viewport")).findElement(By.className("articleDetail")).findElement(By.className("article-container")).findElement(By.className("row")).findElement(By.className("col12")).findElement(By.className("image-container")).findElement(By.tagName("img"));
	        if(img.getAttribute("src").isEmpty()){
	            AssertJUnit.fail("IMAGE IS MISSING ON THE ARTICLE PAGE");
	        }
	        else{
	            verifystatus httpConnection1 = new verifystatus(img.getAttribute("src"));
	            int status = httpConnection1.testHttpConn();
	            if (httpConnection1.testHttpConn() != 200) {
	                AssertJUnit.fail("IMAGE IS BROKEN AND STATUS " + img.getAttribute("src") + " "
	                        + status);
	            }
	        }
	    }

	  @Test(priority=9)
	  //  @Then("^check Headline_MetaInfo_and_Content$")
	    public void  check_Headline_MetaInfo_and_Content() throws IOException, InterruptedException {
	        WebElement Headline = driver.findElement(By.className("page-viewport"))
	                .findElement(By.className("articleDetail"))
	                .findElement(By.className("article-container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("content-col"))
	                .findElement(By.className("content-container"))
	                .findElement(By.className("articleTitle"));
	        if(Headline.findElement(By.tagName("h1")).getText().isEmpty() && Headline.findElement(By.tagName("h2")).getText().isEmpty()){
	            AssertJUnit.fail("HEADLINE/ARTICLE SUMMARY IS MISSING FOR THE SELECTED ARTICLE");
	        }

	        WebElement meta = driver.findElement(By.className("page-viewport"))
	                .findElement(By.className("articleDetail"))
	                .findElement(By.className("article-container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("content-col"))
	                .findElement(By.className("content-container"))
	                .findElement(By.className("socialShare"));
	        //cm.Scroll_to_an_element(meta);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",meta);
	        System.out.println(meta.findElement(By.className("social-text")).getText());

	        if(meta.findElement(By.className("social-text")).getText().isEmpty()){
	            AssertJUnit.fail("SHARE ARTICLE IS MISSING");
	        }

	        Thread.sleep(3000);

	        WebElement Content = driver.findElement(By.className("page-viewport"))
	                .findElement(By.className("articleDetail"))
	                .findElement(By.className("article-container"))
	                .findElements(By.className("row")).get(1)
	                .findElement(By.className("content-col"))
	                .findElement(By.className("content-container"))
	                .findElement(By.className("articleContent"))
	                .findElements(By.tagName("p")).get(1);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Content);

	        System.out.println("Content is >> "+Content.getText());
	        if(Content.getText().isEmpty()){
	            AssertJUnit.fail("CONTENT IS MISSING ON THE PAGE");
	        }
	    }
	  @Test(priority=10)
	//    @Then("^check Previous and Next Links$")
	    public void  check_Previous_and_Next_Links() throws IOException {
	        List <WebElement> next = driver.findElement(By.className("page-viewport")).findElement(By.className("articleDetail")).findElement(By.className("article-container")).findElements(By.className("row")).get(1).findElement(By.className("content-col")).findElement(By.className("article-nav")).findElements(By.className("btn-col"));
	        for (WebElement btn : next){
	        	  ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
	            //cm.Scroll_to_an_element(btn);
	            String href = btn.findElement(By.className("article-btn")).findElement(By.tagName("a")).getAttribute("href");
	            if(href.isEmpty()){
	                AssertJUnit.fail("PREVIOU/NEXT LINK IS NOT WORKING ON THE ARTICLE PAGE");
	            }
	            else{
	                verifystatus httpConnection1 = new verifystatus(href);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("PREVIOU/NEXT LINK IS BROKEN AND STATUS " + href + " "
	                          + status);
	                }
	            }
	        }
	    }
	  @Test(priority=11)
	 //   @Then("^check Related Articles section$")
	    //@Test(priority=6)
	    public void check_Related_Articles_section() throws IOException {
	        List <WebElement> related = driver.findElement(By.className("page-viewport")).findElement(By.className("articles-section")).findElement(By.className("related-articles")).findElement(By.className("related-articles-container")).findElement(By.className("article-grid-container")).findElements(By.className("article-grid-item"));
	        for (WebElement related_arti :related ){
	           // cm.Scroll_to_an_element(related_arti);
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
	            		related_arti);
	            String src = related_arti.findElement(By.className("item-image")).findElement(By.tagName("img")).getAttribute("src");
	            if(src.isEmpty()){
	                AssertJUnit.fail("IMAGE IS MISSING ON THE ARTICLE PAGE UNDER RELATED ARTICLES");
	            }
	            else{
	                verifystatus httpConnection1 = new verifystatus(src);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("IMAGE IS BROKEN AND STATUS " + src + " "
	                            + status);
	                }
	            }

	            String title = related_arti.findElement(By.className("item-content-wrapper")).findElement(By.tagName("h3")).getText();
	            if(title.isEmpty()){
	                AssertJUnit.fail("TITLE IS MISSING ON THE ARTICLE PAGE UNDER RELATED ARTICLES");
	            }
	            String CTA = related_arti.findElement(By.className("item-button")).findElement(By.className("secondary")).findElement(By.tagName("a")).getAttribute("href");
	            if(CTA.isEmpty()){
	                AssertJUnit.fail("IMAGE IS MISSING ON THE ARTICLE PAGE UNDER RELATED ARTICLES");
	            }
	            else{
	                verifystatus httpConnection1 = new verifystatus(CTA);
	                int status = httpConnection1.testHttpConn();
	                if (httpConnection1.testHttpConn() != 200) {
	                    AssertJUnit.fail("IMAGE IS BROKEN AND STATUS " + CTA + " "
	                            + status);
	                }
	            }
	        }
	    }
	//    @Then("^check presence of Share icons$")
	    public void check_presence_of_Share_icons() throws IOException {
	        WebElement share = driver.findElement(By.className("page-viewport")).findElement(By.className("articleDetail")).findElement(By.className("article-container")).findElements(By.className("row")).get(1).findElement(By.className("content-col")).findElement(By.className("content-container")).findElement(By.className("socialShare"));
	        cm.Scroll_to_an_element(share);
	        System.out.println("CHECK THE SHARE TOOLS " + share.findElement(By.className("social-text")).getText());
	        AssertJUnit.assertTrue("TEXT IS NOT MATCHING FOR SHARE ARTICLE",share.findElement(By.className("social-text")).getText().equals("Share this article:"));

	        List<WebElement> icon = driver
	                .findElements(By.xpath("//*[local-name()='svg' and namespace-uri()='http://www.w3.org/2000/svg']"));
	        System.out.println("Total share icons"+icon.size());
	        //assert here no. of icons
	        AssertJUnit.assertTrue("Total share icons not matching", icon.size()==12);
	    }

	//        @Then("^I  scroll down to check Footer links$")
	    public void I_scroll_down_to_check_Footer_links() throws IOException{
	        List<WebElement> links = driver.findElement(By.className("footer"))
	                .findElement(By.className("legal-container"))
	                .findElement(By.className("row"))
	                .findElements(By.tagName("a"));

	        for (WebElement link : links) {
	            //cm=new common();
	            cm.Scroll_to_an_element(link);
	           //System.out.println("Scrolling to an element.."+link);
	            //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
	            String href = link.getAttribute("href");
	            verifystatus httpConnection1 = new verifystatus(href);
	            int status = httpConnection1.testHttpConn();
	            if (httpConnection1.testHttpConn() == 302
	                    || httpConnection1.testHttpConn() == 301) {
	                System.out.println("Privacy Policy OR Terms and Conditions ARE REDIRECTED "
	                        + href);
	            } else if (httpConnection1.testHttpConn() != 200) {
	                AssertJUnit.fail("Privacy Policy OR Terms and Conditions ARE BROKEN AND STATUS "
	                        + href + " Status is >> " + status);
	            }
	        }
	    }

	}


