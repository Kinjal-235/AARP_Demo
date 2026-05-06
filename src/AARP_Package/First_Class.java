package AARP_Package;

import static org.testng.AssertJUnit.assertEquals;
import org.testng.annotations.BeforeMethod;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.validator.PublicClassValidator;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.server.handler.GetElementSize;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class First_Class {
	public class Healthtools {
		WebDriver driver;
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		List<String> SubIndexLinks = new ArrayList<String>();
		List<String> IndexLink = new ArrayList<String>();
		
	
		@BeforeTest
		public void setUp()throws Exception{
			//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
  System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
	         

			driver = new ChromeDriver();	
			
			//driver = new FirefoxDriver();
			driver.manage().window().maximize();
			//driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS) ;
			
		}
			@Test
			public void demomethod1() 
			{
				driver.navigate().to("https://www.aarp.org/health/health_tools.html");
				String strPageTitle = driver.getTitle();
				System.out.println("====== Page Title ======");
				System.out.println(strPageTitle);
				Assert.assertTrue(strPageTitle.equalsIgnoreCase("Health Tools: BMI Calculator, Pill Identifier And More"), "Page title doesn't match");
			
			}
			@AfterTest
			public void demomethod2() {
				if(driver!=null) {
					
			//		driver.findElement(By.xpath(".//*[@id='aarp-begin-content']/header/div[@class='parbase flexibleHeader']"));
					WebElement parent = driver.findElement(By.xpath(".//*[@id='aarp-begin-content']/div[1]/div[2]/div[1]/div/div[2]/div/header/div"));
					WebElement Head1 = parent.findElement(By.className("breadcrumb"));
					WebElement Head2 = parent.findElement(By.className("hidden-xs"));
					WebElement Head3 = parent.findElement(By.tagName("ul"));
					List<WebElement> submenu = Head3.findElements(By.tagName("a"));
					String sub_title = Head1.getText();
					String sub_title2 = Head2.getText();
					System.out.println("======  Page Heading ====== ");
					
					if(sub_title.equals("HEALTH"))
					{	
					System.out.println(sub_title);
				    }
					else 
					{
						System.out.println("Heading Should be 'HEALTH' instead of "+ sub_title);
					}
					
					if(sub_title2.equals("Health Tools"))
					{	
					System.out.println(sub_title2);
					}

					else 
					{
						System.out.println("Sub heading Should be 'Health Tools' instead of "+ sub_title2);
					}
					
					System.out.println("======  Drop Menu ====== :");
					
					 System.out.println("Drop Menu Size is :  "+ submenu.size());
					 for (int i=1; i< submenu.size()+1;i++)
					 {
					 WebElement parent1 = parent.findElement(By.xpath("//*[@id='aarp-begin-content']/div[1]/div[2]/div[1]/div/div[2]/div/header/div/h2/div/ul/li["+i+"]/a"));
					 System.out.println(parent1.getText());
					 }
			System.out.println("====== Page Body Part ======");
			
			WebElement paragraph = driver.findElement(By.xpath(".//*[@id='aarp-begin-content']/div[3]/div[1]/div[2]/div/div/p[1]"));
			String paragraph_str = paragraph.getText();
			String font_size = paragraph.getCssValue("font-size");
			System.out.println("Paragraph font Size is :" + font_size);
			System.out.println(" Paragraph text is displaying Below : ");
			System.out.println(paragraph.getText());
			
			System.out.println("Middle Container Section ");
				
			WebElement Container_row1 = driver.findElement(By.xpath(".//*[@id='aarp-begin-content']/div[3]"));
			List<WebElement> row1 = Container_row1.findElements(By.className("col"));
			
			System.out.println("====== First Row Verification ======");
			for (int j=1; j < 6; j++)
				
			{
				WebElement Container_test = driver.findElement(By.xpath(".//*[@id='aarp-begin-content']/div[3]/div[1]/div[3]/div/div/div/div["+j+"]"));
				
			
				WebElement image = Container_test.findElement(By.tagName("img"));
			String image_src = image.getAttribute("src"); 
				
				System.out.println(" Container "+j+" Image src : " +image_src);
				
				WebElement Container_header = Container_test.findElement(By.tagName("h3"));
				System.out.println("--------------------------------");
				
				System.out.println("Container Heading Text : "+ Container_header.getText());
				
				WebElement Container_txt_desc = Container_test.findElement(By.tagName("p"));
				
				System.out.println("--------------------------------");
				
				System.out.println("Container Description text : "+ Container_txt_desc.getText());
				
				System.out.println("________________________________");
				
				
				
				
			}
			
			
			}

		
		}

	}}
	

