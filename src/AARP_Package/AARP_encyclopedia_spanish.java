package AARP_Package;


import static org.testng.AssertJUnit.assertTrue;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import java.io.IOException;
import java.net.MalformedURLException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import AARP_Package.verifystatus;
import org.testng.annotations.Test;

public class AARP_encyclopedia_spanish {

	  WebDriver driver;
	   // protected WebDriverWait wait = new WebDriverWait(driver, 90);
	    List<String> messages = new ArrayList<String>();
	    String dispMessage = null;
	   // String URL = "http://healthtools.aarp.org/health-encyclopedia";
	   // String URL = "http://healthtools.aarp.org/enciclopedia-medica";
	    String URL = "http://healthtools.aarp.org/learning-center-a";
	   
	@BeforeTest
		
		public void setUp()throws Exception
		{
			//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
			 System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
	         
			driver = new ChromeDriver();	
		   // driver = new FirefoxDriver();

		   driver.manage().window().maximize();
					
			 driver.get(URL);
		}
	
	//@Test(priority=1)
	public void EN_ESPANOL_link() throws InterruptedException
	{
	  System.out.println("========== Check EN_ESPANOL_link ==========");
			
     try 
		
     {
   	   WebElement Link_button = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"hl-contentArea\")/div[1]/div[1]/div[1]/div[1]/div[5]/a[1]")));
       String EN_ES_Link = Link_button.getText();
       if(EN_ES_Link.equals("EN ESPAÑOL"))
       {
       System.out.println("EN ESPAÑOL  Link is Displaying");
       }
       else 
       {
       System.out.println("English link displaying");
       }
       												
      // Link_button.click();
      
       
	}
   	catch (Exception e) 
		{
			messages.add("Link is Missing  " + driver.getCurrentUrl());
		}	     		          		           
	}
	
	//@Test(priority=2)
	public void Check_HEALTH_ENCYCLOPEDIA_Container () throws InterruptedException
	{
		  Thread.sleep(8000);
		System.out.println("========== Check Image ==========");
	  
	  WebElement Image_src = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"hl-contentArea\")/div[1]/div[1]/div[1]/div[1]/div[2]/a[1]/img[1]")));
	  String Image_string = Image_src.getAttribute("src");
      System.out.println(Image_string);
       
       
      System.out.println("========== Check Title ==========");
      WebElement Container_Title = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"hl-contentArea\")//h1[@class=\"title-steelgray\"]")));
	  String Title_text = Container_Title.getText();
	  System.out.println("Title text is  : " + Title_text);
		
	}
	
	//@Test(priority=3)
	public void testHEALTHENCYCLOPEDIA() throws InterruptedException, IOException{
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
	//	List<String> IndexLink = new ArrayList<String>();

	/*	List<WebElement> navlinks = driver.findElement(By.className("div-margin-t-small")).findElement(By.className("alphalinks")).findElements(By.className("hl-atoz-letter"));
			for(WebElement nav : navlinks)
			{
				List<WebElement> navlink = nav.findElements(By.tagName("a"));
				for(int i = 0;i<navlink.size();i++)
				{
					String href = navlink.get(i).getAttribute("href");
					System.out.println(" ==== Top A - Z Main Index Link Check ==== ");
					System.out.println("A - Z Link :"+ href );
					
					
					verifystatus httpConnection1 = new  verifystatus(href);
					
					System.out.println("A - Z Link Status : " + httpConnection1.testHttpConn() );
		    		if (httpConnection1.testHttpConn() != 200) 
		    		{
		    			messages.add("links broken from the atoz navigation links "+href);
		           }
				}
			}*/
		//String src = driver.findElement(By.partialLinkText("EN ESPAÑOL")).getAttribute("href");
		String src = driver.findElement(By.partialLinkText("IN ENGLISH")).getAttribute("href");
		
		
		System.out.println("Link Text" + src);
		verifystatus httpConnection1 = new  verifystatus(src);
		if (httpConnection1.testHttpConn() != 200) 
		{
			messages.add("'EN ESPAÑOL'link is broken below the atoz navigation links "+src);
													
		}
			
			List <WebElement> commons = driver.findElement(By.className("commonlinks-font-13")).findElements(By.tagName("div"));
			
		
			for(WebElement common : commons){
				List<WebElement> links = common.findElements(By.tagName("a"));
				
				System.out.println("===== Check Common links =====");
				for(WebElement lik : links)
				{
					String href = lik.getAttribute("href");
					
					System.out.println("Link URL :" + href);
					verifystatus httpConnection2 = new  verifystatus(href);
					System.out.println("Status : " + httpConnection2.testHttpConn());
					
					if (httpConnection2.testHttpConn() != 200)
					{
						messages.add("links broken from the Common symtom list "+href);
						
					}
				
					
					
		}
	}
			
		 				 
			if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			assertTrue(dispMessage, dispMessage == null);
	       
		} 
		
	@Test(priority=1)
	public void test_HEALTHENCYCLOPEDIA_sub_link() throws InterruptedException, IOException
	{
		List<String> messages = new ArrayList<String>();
		//String dispMessage = null;
		List<String> IndexLink = new ArrayList<String>();

		List<WebElement> navlinks = driver.findElement(By.className("div-margin-t-small")).findElement(By.className("alphalinks")).findElements(By.className("hl-atoz-letter"));
			for(WebElement nav : navlinks)
			{
				List<WebElement> navlink = nav.findElements(By.tagName("a"));
				System.out.println(" ==== Top A - Z Main Index Link Check ==== ");
				for(int i = 0;i<navlink.size();i++)
				{
					String href = navlink.get(i).getAttribute("href");
					
					System.out.println("A - Z Link :"+ href );
					
					verifystatus httpConnection1 = new  verifystatus(href);
					
					System.out.println("A - Z Link Status : " + httpConnection1.testHttpConn() );
		    		
					System.out.println("--------------------");
					if (httpConnection1.testHttpConn() != 200) 
		    		{
		    			messages.add("links broken from the atoz navigation links "+href);
		    		}
				
					else
					{
					IndexLink.add(href);
					}
				}
			}
			for (int i = 0; i < (IndexLink.size()-1); i++) 
			{
				driver.get(IndexLink.get(i));
				
				  //List<WebElement> sub_index_links = driver.findElement(By.className("commonlinks-encyclopediaList")).findElements(By.className("encyclopediaList"));
				  WebElement List_area = driver.findElement(By.xpath("id(\"hl-contentArea\")//div[@class='section parbase contentWrapper']"));
				
				  List<WebElement> sub_index_links = List_area.findElements(By.tagName("a"));
				  
				  //List<WebElement> sub_index_links = driver.findElement(By.className("section parbase contentWrapper")).findElements(By.tagName("a"));
				  
				System.out.println("====== Check Sub Links ======");
				System.out.println(sub_index_links.size());
				for(WebElement sub_index_link: sub_index_links )
				{
					//WebElement sublink = sub_index_link.findElement(By.tagName("a"));
					//String sub_href = sublink.getAttribute("href"); 
					String sub_href = sub_index_link.getAttribute("href"); 
					verifystatus httpConnection1 = new  verifystatus(sub_href);
					if (httpConnection1.testHttpConn() == 200) 
					{
						System.out.println("Sub Link URL "+sub_href );
						
						System.out.println("Sub Link status "+httpConnection1.testHttpConn() );

						System.out.println("----------------------");
						messages.add("links atoz navigation links "+sub_href);
						
					}
					else
					{
						messages.add("links broken from the atoz navigation links "+sub_href);
					}
	
				}
			}
		}
	
	}
