package task;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class finalTask {
	  WebDriver w=new ChromeDriver();
  @Test
  public void task() throws IOException, InterruptedException {
	 
	 
	  FileReader fr=new FileReader("C:\\Users\\Hemanth.thummala\\eclipse-workspace\\seleniumpractice\\task\\src\\task\\inputdata.properties");
	  Properties p=new Properties();
	  p.load(fr);
	
	  w.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	
	
	WebElement w1=w.findElement(By.id("first_name"));
	w1.sendKeys(p.getProperty("fname"));
	System.out.println(w1.getAttribute("value"));
	WebElement w2=w.findElement(By.id("last_name"));
	w2.sendKeys(p.getProperty("lname"));
	System.out.println(w2.getAttribute("value"));
	WebElement w3=w.findElement(By.id("email"));
	w3.sendKeys(p.getProperty("mailid"));
	System.out.println(w3.getAttribute("value"));
	WebElement w4=w.findElement(By.id("phone"));
	w4.sendKeys(p.getProperty("phonenum"));
	System.out.println(w4.getAttribute("value"));
	
	WebElement w5=w.findElement(By.id("organization"));
	w5.sendKeys(p.getProperty("company"));
	System.out.println(w5.getAttribute("value"));
	Select s=new Select(w.findElement(By.xpath("//select[@class='addressCountry form-control']")));
	s.selectByVisibleText(p.getProperty("cname"));
	Select SS=new Select(w.findElement(By.id("users")));
	SS.selectByVisibleText(p.getProperty("users1"));
	
	WebElement w6=w.findElement(By.id("hostname"));
	w6.sendKeys(p.getProperty("webadd"));
	System.out.println(w6.getAttribute("value"));
	WebElement w7=w.findElement(By.id("tos"));
	w7.click();
	WebElement w9=w.findElement(By.xpath("//button[@class='btn btn-success btn-trial']"));
	w9.click();
	Thread.sleep(2000);
	
  }
  @BeforeTest
  public void browesr() throws InterruptedException, IOException {
	  FileReader fr=new FileReader("C:\\Users\\Hemanth.thummala\\eclipse-workspace\\seleniumpractice\\task\\src\\task\\inputdata.properties");
	  Properties p=new Properties();
	  p.load(fr);
	
	  w.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	w.get(p.getProperty("url"));
	Thread.sleep(1000);
	String s1=w.getWindowHandle();
	w.switchTo().newWindow(WindowType.TAB);
	
	String s2=w.getWindowHandle();
	w.get(p.getProperty("url1"));  
	w.switchTo().window(s1);
	  
  }
  @AfterTest
  public void browserClose() {
	  System.out.println(w.getTitle());
	  w.quit();
	 
  }
}
