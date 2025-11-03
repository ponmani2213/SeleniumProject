package online.actitime.tasks.com;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import online.actitime.testbase.com.BaseClass;

public class CreateCustomer extends BaseClass {
	@Test
		public void testCreateCustomer() {
			 
			 tp.clickOnTasks(driver);
			 tp.addNewButton(driver);
			 driver.findElement(By.xpath("//div[text()='New Customer']")).click();
			 String CusName = xlib.getExcelData("CreateCustomer", 1, 0);
			 String Desc = xlib.getExcelData("CreateCustomer", 1, 1);
			 driver.findElement(By.xpath("(//input[@placeholder='Enter Customer Name'])[2]")).sendKeys(CusName);
			 driver.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(Desc);
			 driver.findElement(By.xpath("//div[text()='Create Customer']")).click();
  }
	
}
