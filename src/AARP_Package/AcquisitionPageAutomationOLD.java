package AARP_Package;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeClass;
import java.util.List;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import AARP_Package.verifystatus;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;

public class AcquisitionPageAutomationOLD {
	static WebDriver driver;
	
	static String URL = "https://www.stage-aarpmedicareplans.uhc.com/";
	ArrayList<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeClass
	public static void startWebDriver() {
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);

	}

	@BeforeMethod
	public void clearDriver() {
		driver.manage().deleteAllCookies();
	}

	@Test(priority = 1)
	public void Check_Global_Search() throws Exception {
		check_Search_Field();
		check_PlaceHolder_Text();
		check_SearchMagnifier();
		check_SearchFunctionality();
		check_SearchResultPage();
		
	}
	
	public void check_Search_Field() {

		System.out.println("==================Search_Field Test Case Start==================");

		// Check Search Field
		try {

			WebElement Search_Field = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.className("nav-search")));
			System.out.println("Global Search Present on Page");
			
		} catch (Exception e) {
			messages.add("Global Search is not Present on Page, URL:- "+ driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
	
	public void check_PlaceHolder_Text() {

	
		// Check PlaceHolder Text
		try {
			WebElement searchtxtBox = driver.findElement(
					By.cssSelector("input[placeholder='Enter search']"));
			String placeHolder = searchtxtBox.getAttribute("placeholder");

			if (!placeHolder.equals("Enter search")) {
				messages.add(
						"Placeholder text inside the Search text box should be 'Enter search' on "
								+ driver.getCurrentUrl());
			}else {
				System.out.println("Placeholder text is as expected ");
			}
			
		} catch (Exception e) {
			messages.add("Placeholder text is not in search widget, URL:- "+ driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}

	public void check_SearchMagnifier() {

		// Check Search Magnifier
		try {

			WebElement SearchMagnifiericon = driver
					.findElement(By.xpath("//button[@id='nav_search_icon']"));
			if (!(SearchMagnifiericon.isDisplayed())) {
				messages.add("Search Magnifier icon is missing " + driver.getCurrentUrl());
			} else {
				System.out.println("------------------");
				System.out.println("Search Magnifier icon is displayed on " + driver.getCurrentUrl());
				
			}
			
		} catch (Exception e) {
			messages.add("Search Magnifier icon is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
	
	public void check_SearchFunctionality() {

			// Check Search Field
		try {

			WebElement searchtxtBox = driver.findElement(
					By.cssSelector("input[placeholder='Enter search']"));
			searchtxtBox.clear();
			searchtxtBox.sendKeys("asthma");
			
			WebElement SearchMagnifiericon = driver
					.findElement(By.xpath("//button[@id='nav_search_icon']"));
			 SearchMagnifiericon.click();
			System.out.println(
						"Enter search term diabetes and click search icon ");
			 System.out.println(
						"Search term redirected to " + driver.getCurrentUrl());
			
		} catch (Exception e) {
			messages.add("Search functionality is not working "+ driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
	public void check_SearchResultPage() {
		// Check Search Field
		try {

			Thread.sleep(5000);
			WebElement ResultPage = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-div-threecol-body")));
			
			System.out.println("Result page content: "+ResultPage.getText());
			if (ResultPage.getText().trim().isEmpty()) {
				messages.add("Overview section empty on " + driver.getCurrentUrl());
			}
			// Check link list

			try {
				List<WebElement> LinkList = driver.findElements(
						By.xpath("//div[@id='hl-productresults']//a"));

				System.out.println("Total no of links = " + LinkList.size());
				System.out.println("------------------");
				for (WebElement e : LinkList) {
					String links = e.getAttribute("href");
					verifystatus httpConnection = new verifystatus(links);
					if (httpConnection.testHttpConn() != 200) {
						messages.add("Links are broken " + links);
					}
					System.out.println(e.getText());
				}

			} catch (Exception e) {
				messages.add("Featured Learning Centers content links are missing on " + driver.getCurrentUrl());
			}
		} catch (Exception e) {
			messages.add("Search Result is missing on " + driver.getCurrentUrl() + e.toString());
		}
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
