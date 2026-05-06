package AARP_Package;

import static org.junit.Assert.assertNotNull;
import java.util.ArrayList;
import java.util.List;

import org.junit.Ignore;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AcquisitionAutomation {
	static WebDriver driver;

	static String URL = "https://www.stage-aarpmedicareplans.uhc.com";
	
	ArrayList<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeClass
	public static void startWebDriver() {   
		System.setProperty("webdriver.chrome.driver", "F:\\Automation_Talix\\AARP_demo\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);

	}

	@BeforeMethod
	public void clearDriver() {
		driver.manage().deleteAllCookies();
	}

	@Test
	public void Check_Search_Result_Page() {
		List<String> checkLinks = new ArrayList<String>();

		checkLinks.add("/search?q1=asthma&searchloc=header");
		checkLinks.add("/search?q1=heart%20burn&searchloc=header");
		checkLinks.add("/search?q1=diabetes&searchloc=header");
		checkLinks.add("/search?q1=cancer&searchloc=header");
		checkLinks.add("/search?q1=arthritis&searchloc=header");
		checkLinks.add("/search?q1=knee%20pain&searchloc=header");
		checkLinks.add("/search?q1=depression&searchloc=header");
		checkLinks.add("/search?q1=fever&searchloc=header");
		checkLinks.add("/search?q1=gerd&searchloc=header");
		
		for (String checkLink : checkLinks) {

			driver.get(URL + checkLink);
			
			WebElement searchTabs = driver.findElement(By.xpath("//div[@id='hl-div-threecol-body']/h1"));

			System.out.println("------------------");
			System.out.println("For Search Term: " + searchTabs.getText());

			try {

				List<WebElement> LinkList = driver.findElements(By.xpath("//div[@id='hl-productresults']//a"));

				if (!(LinkList.isEmpty())) {

					System.out.println("Total no of links = " + LinkList.size());
					for (WebElement e : LinkList) {
						String links = e.getAttribute("href");
						verifystatus httpConnection = new verifystatus(links);
						if (httpConnection.testHttpConn() != 200) {
							messages.add("Links are broken: " + links);
						}
						System.out.println("Search result link is: " + e.getText());
						}
				} else {
					messages.add("No results were found for " + driver.getCurrentUrl());
				}

			} catch (Exception e) {
				messages.add("abc " + driver.getCurrentUrl());
			}
			
		}
		String dispMessage = "";
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
	}

	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}

}
