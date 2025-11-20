package selenium_Automation_Practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QuestLogin {

	
	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://quest.productdossier.com/quest/plm/content/container.jsp");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		WebElement username = driver.findElement(By.xpath("//*[@id=\"login\"]"));
		username.sendKeys("shaik.yaseen");
		Thread.sleep(2000);
		
		WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Skyaseen@3");
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.xpath("//*[@id=\"login_btn\"]"));
		login.click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//li[@tabid='My Timesheet New']")).click();
		Thread.sleep(2000);
		
		WebElement plus = driver.findElement(By.xpath("//*[@id=\"addUDAId\"]"));
		plus.click();
		Thread.sleep(2000);
		
		WebElement project = driver.findElement(By.xpath("//*[@id=\"TS_UDA_ACT_PROJECT\"]"));
		project.sendKeys("DP000918(TCOE | Indian Overseas Bank (C0420))");
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		
		WebElement Activity = driver.findElement(By.xpath("//md-input-container[@id=\"categoryCombo\"]"));
		Activity.click();
		Thread.sleep(1000);
		
		WebElement ActivitySelected = driver.findElement(By.xpath("(//md-select-menu[@class=\"_md md-overflow\"]//div[4])[1]"));
		ActivitySelected.click();
		
		
		
		
		
	}

}
