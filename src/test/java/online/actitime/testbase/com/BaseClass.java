package online.actitime.testbase.com;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageclasses.Taskpage;

public class BaseClass {
	public WebDriver driver;
	public Taskpage tp;
	public ExcelLibrary xlib;
	
	@BeforeClass
	  public void testOpenBrowser() {
		  System.setProperty("webdriver.chrome.driver", "D:\\Maven Project\\exeFiles\\chromedriver.exe");
		  driver = new ChromeDriver();
		  tp = new Taskpage();
		  xlib = new ExcelLibrary();
		  driver.manage().window().maximize();
		  driver.get("https://online.actitime.com/pr1/login.do");
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}
	@BeforeMethod
	  public void testlogin() {
		String un = xlib.getExcelData("Login", 1, 0);
		String pwd = xlib.getExcelData("Login", 1, 1);
		driver.findElement(By.id("username")).sendKeys(un);
		driver.findElement(By.name("pwd")).sendKeys(pwd);
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		  
	}

	@AfterMethod
	  public void testLogout() {
		  driver.findElement(By.id("logoutLink")).click();
	}
	@AfterClass
	public void testCloseBrowser() {
		  System.out.println("Close Browser");
	}
}
