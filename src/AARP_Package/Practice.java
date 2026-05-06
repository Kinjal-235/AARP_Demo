package AARP_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

@Test
public class Practice {
WebDriver driver;

@BeforeTest

public void setUp() throws Exception {
	System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
	driver = new FirefoxDriver();

	driver.manage().window().maximize();

	driver.get("https:opensource-demo.orangehrmlive.com/");
}

public void check_hover() throws Exception
{
	Thread.sleep(5000);
	WebElement User_name = driver.findElement(By.xpath("//input[@id='txtUsername']"));
	User_name.clear();
	User_name.sendKeys("Admin");
	
	WebElement Pass_ward = driver.findElement(By.xpath("//input[@id='txtPassword']"));
	Pass_ward.clear();
	Pass_ward.sendKeys("admin123");
	
	WebElement Login_ele = driver.findElement(By.xpath("//input[@id='btnLogin']"));
	
	Login_ele.click();
	Thread.sleep(5000);
	Actions action = new Actions(driver);
	WebElement Menu_ele = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='wrapper']/div[@class='menu']/ul[1]/li[1]")));
	
	WebElement Button_ele = Menu_ele.findElement(By.tagName("a"));
	 action.moveToElement(Button_ele).build().perform();

    action.moveToElement(Button_ele).build().perform();

    Thread.sleep(3000);

	WebElement Usermanage_ele = Menu_ele.findElement(By.xpath("//a[@id='menu_admin_UserManagement']"));

	action.moveToElement(Usermanage_ele).build().perform();
	WebElement user_ele = Usermanage_ele.findElement(By.xpath("//a[@id='menu_admin_viewSystemUsers']"));

   Thread.sleep(5000);

    action.moveToElement(user_ele).build().perform();
}


}
