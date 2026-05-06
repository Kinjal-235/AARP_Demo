package AARP_Package;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class New_Demo_List_Test {
	
	
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeTest
	public void setUp() throws Exception {
		// System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		 driver = new ChromeDriver();
		//driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://select2.org/selections");
	}

	@Test(priority = 1)
	public void Check__page_contents () throws Exception {
		
		Check_Drop_down_list();
	}
	
	public void Check_Drop_down_list() throws Exception {

		Thread.sleep(3000);
		System.out.println("========== Check Drop down value ==========");
		
		WebElement Drop_down_Element = driver.findElement(By.xpath("//span[@class='select2-selection select2-selection--single']"));
		
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
				Drop_down_Element);
		
		
		Drop_down_Element.click();
		
		List<WebElement> Result_DropDown = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//span[@class='select2-results']"))).findElement(By.tagName("ul")).findElements(By.tagName("li"));
		
		
		System.out.println("Total Number of result found : " + Result_DropDown.size());
		
		System.out.println("Selected text is " + Result_DropDown.get(5).getText());
		
	    Result_DropDown.get(5).click();
		
		
	}

}
