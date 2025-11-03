package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Taskpage {
	@FindBy(xpath="//a[@href='/pr1/tasks/tasklist.do']")
	WebElement taskTab;
	@FindBy(xpath="//div[@class='addNewButton']")
	WebElement addNewButton;
	
	
	public void clickOnTasks(WebDriver driver) {
		driver.findElement(By.xpath("//a[@href='/pr1/tasks/tasklist.do']")).click();
		//taskTab.click();
	}
	public void addNewButton(WebDriver driver) {
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		//addNewButton.click();
	}

}

