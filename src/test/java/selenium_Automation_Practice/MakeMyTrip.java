package selenium_Automation_Practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakeMyTrip {


	
	public static void main(String[] args) throws InterruptedException, AWTException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		//driver.get("https://www.youtube.com/");
		Thread.sleep(3000);
		
		WebElement span = driver.findElement(By.xpath("//*[@id=\"SW\"]/div[1]/div[2]/div[2]/div/section/span"));
		span.click();
		Thread.sleep(2000);
		
		WebElement travelcard = driver.findElement(By.xpath("//*[@id=\"SW\"]/div[3]/span"));
		travelcard.click();
		Thread.sleep(2000);
		
		WebElement fromcity = driver.findElement(By.xpath("//*[@id=\"fromCity\"]"));
		fromcity.click();
		Thread.sleep(2000);
		
		WebElement selectcity = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input"));
		selectcity.sendKeys("Chennai");
		Thread.sleep(2000);
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		
		WebElement tocity = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[2]/label"));
		tocity.click();
		Thread.sleep(2000);
		
		WebElement selecttocity = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[2]/div[1]/div/div/div[1]/input"));
		selecttocity.sendKeys("New Deldhi");
		Thread.sleep(2000);
		Robot t=new Robot();
		t.keyPress(KeyEvent.VK_DOWN);
		t.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		t.keyPress(KeyEvent.VK_ENTER);
		t.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		
		WebElement departure = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[3]/div[1]/div/div/div/div[2]/div/div[2]/div[2]/div[3]/div[2]/div[2]/div/p[1]"));
		departure.click();
		Thread.sleep(2000);

		
		WebElement returnjourney = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[4]/div[2]/label/span"));
		returnjourney.click();
		Thread.sleep(2000);
		
		WebElement selectdate = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[1]/div[3]/div[1]/div/div/div/div[2]/div/div[2]/div[2]/div[3]/div[3]/div[4]/div"));
		selectdate.click();
		Thread.sleep(2000);
		
		WebElement specialfare = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[2]/div[1]/div[2]/div[2]/div[1]/span/span"));
		specialfare.click();
		Thread.sleep(2000);
		
		WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/div[3]/div[1]/div[1]/span/input"));
		checkbox.click();
		Thread.sleep(2000);
		
		WebElement search = driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div/div[2]/p/a"));
		search.click();
		Thread.sleep(2000);
		
		//WebElement close = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div/div/div[1]/span[2]"));
		//close.click();
		//Thread.sleep(2000);
		//driver.close();
		/*
		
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
		
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert= driver.switchTo().alert();
		String AlertText = alert.getText();
		System.out.println("Alert Message: "+ AlertText);
		alert.accept();
		
		/*
		
		WebElement SearchBar = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input"));
		SearchBar.click();
		Thread.sleep(1000);
		SearchBar.sendKeys("SDET QA");
		
		
		WebElement searchIcon = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/button"));
		searchIcon.click();
		Thread.sleep(5000);
		*/
		driver.close();
		driver.quit();
	}


}
