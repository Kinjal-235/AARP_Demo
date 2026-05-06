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

public class DiseasesNConditionsTabOld {
	static WebDriver driver;

	static String URL = "https://healthtools-stage.aarp.org/learning-center";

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

	@Test(enabled = true, priority = 1, description = "In this test we are checking H2 tag(Health Tools \\ Diseases & Conditions) exist")
	public void TestPageTitle() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Page Title Test Case Start==================");

		// Check Title
		try {
			Thread.sleep(5000);
			WebElement title = driver.findElement(By.cssSelector("h2"));
			if (!(title.isDisplayed())) {
				messages.add(" 'Health Tools \\ Diseases & Conditions' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(title.getText() + " Title is displayed on " + driver.getCurrentUrl());
			}
		} catch (Exception e) {
			messages.add("'Health Tools \\ Diseases & Conditions' Title is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Page Title Test Case Ends==================");
	}

	@Test(enabled = true, priority = 2, description = "In this test we are checking Total no of tabs  and active tab title.")
	public void TestTabs() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Tabs Test Case Start==================");

		// Check Tabs
		try {

			List<WebElement> tabs = driver
					.findElements(By.xpath(".//div[@class='col-lg-12']/div/ul[@class='tabs']/li"));

			System.out.println("Total Tabs are: " + tabs.size());
			for (int i = 0; i < tabs.size(); i++) {
				String Tab_Name = tabs.get(i).getText();
				System.out.println(" Tab - " + Tab_Name);

			}

			// Check For Title Diseases & Conditions
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//div[@class='col-lg-12']/div/ul[@class='tabs']/li[1]")).getText();
				System.out.println("Highlighted Tab: " + titleSecond);
				if (!titleSecond.equals("Diseases & Conditions")) {
					messages.add("Diseases & Conditions text is missing inside Title on " + driver.getCurrentUrl());
				}

			} catch (Exception e) {
				messages.add("Diseases & Conditions text is missing inside Title on " + driver.getCurrentUrl());
			}

		} catch (Exception e) {
			messages.add("Health Tools Tabs are missing on " + driver.getCurrentUrl());
		}
		
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Tabs Test Case Ends==================");
	}

	@Test(enabled = true, priority = 3, description = "In this test we are checking Powered by Talix logo exist or not.")
	public void TestPoweredbyTalixlogo() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Powered by Talix Logo Test Case Start==================");

		// Check Talix Logo
		try {

			WebElement logo = driver.findElement(By.cssSelector(".ht_healthline_logo"));
			if (!(logo.isDisplayed())) {
				messages.add("Talix logo is missing " + driver.getCurrentUrl());
			} else {
				System.out.println("Talix logo is displayed on " + driver.getCurrentUrl());
			}

		} catch (Exception e) {
			messages.add("Talix logo is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Powered by Talix Logo Test Case Ends==================");
	}

	@Test(enabled = true, priority = 4, description = "In this test we are checking Search Widget and then back to Landing page.")
	public void TestSearch_Section() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Search Widget Test Case Start==================");

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");

			try {
				WebElement searchtxtBox = searchWidget.findElement(
						By.cssSelector("input[placeholder='Search Health Articles on Diseases and Conditions']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Search Health Articles on Diseases and Conditions")) {
					messages.add(
							"Placeholder text inside the Search text box should be 'Search Health Articles on Diseases and Conditions' on "
									+ driver.getCurrentUrl());
				}

				// Checked Search Magnifier icon.
				try {
					WebElement SearchMagnifiericon = searchtxtBox
							.findElement(By.xpath("//span//button[@type='submit']"));
					if (!(SearchMagnifiericon.isDisplayed())) {
						messages.add("Search Magnifier icon is missing " + driver.getCurrentUrl());
					} else {
						System.out.println("Search Magnifier icon is displayed on " + driver.getCurrentUrl());
					}
				} catch (Exception e) {
					messages.add("Search Magnifier icon is missing on " + driver.getCurrentUrl());
				}
				searchtxtBox.clear();
				searchtxtBox.sendKeys("as");

				WebElement drpdon = new WebDriverWait(driver, 10)
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-autowhatever-1--item-2")));
				String selctedterm = drpdon.getText();

				drpdon.findElement(By.tagName("a")).click();
				Thread.sleep(15000);
				System.out.println(
						"Click term from Search suggestion list dropdown and redirected to " + driver.getCurrentUrl());
				try {
					Thread.sleep(5000);
					WebElement overviewSection = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='TOC_TITLE_1']")));
					
					System.out.println("Result page content: "+overviewSection.getText());
					if (overviewSection.getText().trim().isEmpty()) {
						messages.add("Overview section empty on " + driver.getCurrentUrl());
					}

				} catch (Exception e) {
					messages.add("Search Result is missing on " + driver.getCurrentUrl() + e.toString());
				}
				driver.navigate().back();
				driver.navigate().refresh();
			} catch (Exception e) {
				// TODO: handle exception
			}
		} catch (Exception e) {
			messages.add("Search section is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Search Widget Test Case Ends==================");
	}

	@Test(enabled = true, priority = 5, description = "In this test we are checking 'Featured Learning Centers' Title, Description and total no of links.")
	public void TestFeaturedLearningCentersSection() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Featured Learning Centers Section Test Case Start==================");

		// Check Title
		try {
			Thread.sleep(5000);
			WebElement FeatherdTitle = driver.findElement(By.cssSelector(".row  h2"));
			if (!(FeatherdTitle.isDisplayed())) {
				messages.add("'Featured Learning Centers' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(FeatherdTitle.getText() + " Title is displayed on " + driver.getCurrentUrl());
			}
			// Check Featured Learning Centers Description
			try {
				WebElement DnCText = driver.findElement(By.cssSelector(".ht_conditionlist div:nth-child(3)"));
				if (!DnCText.getText().equals(
						"Learning Center provides comprehensive information on over 1,000 of the most common diseases and conditions.")) {
					messages.add("Mismatch Description  " + DnCText.getText() + " on " + driver.getCurrentUrl());
				} else {
					System.out.println("Descrition text is " + DnCText.getText() + " on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Description is missing for Featured Learning Centers  " + driver.getCurrentUrl());
			}
			// Check Learning Center link list
			try {
				List<WebElement> LinkList = driver.findElements(
						By.xpath("//div[@class='main-content']//ul[@class='link-list link-list-3']/li/a"));

				System.out.println("Total no of links = " + LinkList.size());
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
			messages.add("Featured Learning Centers content missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Featured Learning Centers Section Test Case Ends==================");
	}

	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}
}
