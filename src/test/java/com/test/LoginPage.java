package com.test;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.basecls.Base_Class;

public class LoginPage extends Base_Class {

	public static void main(String[] args) throws InterruptedException {
//		browseLaunch("FireFox");
//		launchURL("https://demoqa.com/login");
//		Scanner sc =new Scanner(System.in);
//		String browser = sc.next();
//		if(browser.equalsIgnoreCase("firefox")) {
//			System.setProperty(null, null);
//			driver.get(null);
//		}
//		else {
//			System.out.println("Invalid Browser");
//		}
//		Dimension size=new Dimension();
//		driver.manage().window().setSize(null);
//		
//		Point p=new Point();
//		driver.manage().window().setPosition(null);
		
//		WebElement f1=driver.findElement(By.xpath("//tagname[@attributename='attributevalue']"));
//		List<WebElement> f2=driver.findElements(By.xpath("//tagname[@attributename='attributeValue']"));
		
//		Xpath by text(When attribute is not present)
		//tagname[text()='text value']
		
//		When attribute value is partially dinamic
//		by text----//tagname[contains(text(),'text value')]
//		by attribute----//tagname[contains(@attribute(),'value')]
//		Traversing-----/axis::tagname
		
//		org.openqa.selenium.Dimension size = f1.getSize();
//		int height = size.getHeight();
//		int width = size.getWidth();
//		
//		org.openqa.selenium.Point location = f1.getLocation();
//		int x = location.getX();
//		int y=location.getY();
		System.setProperty("webdriver.geckodriver.driver", "C:\\Users\\dumt783\\eclipse-workspace\\Automation\\Driver\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
//		List<WebElement> elements = driver.findElements(By.tagName("a"));
//		System.out.println(elements.size());
////		for(WebElement x1:elements) {
////			if(x1.getAttribute("value").equals("dance")||x1.getAttribute("value").equals("Durai")) {
////				x1.click();
////			}
//		for(int i=0;i>=elements.size();i++) {
//			elements.get(i).click();
//		}
//			System.out.println(x1.getAttribute("href"));
//			driver.quit();
//		}
//		driver.findElement(By.id("APjFqb")).sendKeys("SELENIUM");
//		Thread.sleep(3000);
//		String sp="//span[contains(text(),'selenium')]";
//		List<WebElement> e1 = driver.findElements(By.xpath(sp));
//		int size = e1.size();
//		System.out.println(size);
//		
//		for(int i=0;i<=size;i++) {
//			WebElement w1 = e1.get(i);
//			String text = w1.getText();
//			System.out.println(text);
//		}
//		e1.get(size-1).getText();
		
//		dropdown:
//			Select s=new Select();
		
//		Webtable:
//			 List<WebElement> trow = driver.findElements(By.tagName("tr"));
//			for(WebElement alltr:trow) {
//				List <WebElement> tdata = driver.findElements(By.tagName("td"));
//				for(WebElement alltd:tdata) {
//				if(alltd.getText().equals("Durai")) {
//					System.out.println(alltd.getText());
//				}
//			}
//			}
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,500)");
//		js.executeScript("window.scrollBy(0,-500)");
//		js.executeScript("arguments[0].scrollIntoView(true)", W);
//		js.executeScript("arguments[0].setAttribute('value','Durai')",w);
//		js.executeScript("arguments[0].click()", w);
//		js.executeScript("arguments[0].setAttribute('style','Background:green;border:2px yellow');",w);
		
//		Screen Shot:
//			TakesScreenshot ts=(TakesScreenshot)driver;
//		File source=ts.getScreenshotAs(OutputType.FILE);
//		File des=new File("");
//		FileUtils.copyFile(source, des);	
//		Actions:
//			Actions a=new Actions(driver);
//			Move to element-----a.moveToElement(w1).perform();
//			drag and drop----a.dragAndDrop(source, dest).perform();
//			Right click------a.contextClick(w).perform();
//			a.clickAndHold(source).moveToElement(des).relese().perform();
//			a.doubleClick(w1);
//		Robot class:
//			Robot r=new Robot();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
		
//		Alert:
//			Alert a=driver.switchTo().alert();
//		a.accept();
//		a.dismiss();	
//		a.sendKeys("Durai");
//		a.getText();
//		driver.switchTo().defaultContent();
//		Window handle:
//			two windows:
//				
//		String parentID = driver.getWindowHandle();
//		WebElement f1 = driver.findElement(By.id("username"));
//		f1.click();
//		Set<String> allwindow = driver.getWindowHandles();
//		for(String X:allwindow) {
//			if(!parentID.equals(X)) {
//				driver.switchTo().window(X);
//				driver.switchTo().defaultContent();
//			}
//		}
//		More then 2 windows:
//			String ParentID1=driver.getWindowHandle();
//		Set<String> allwindow1 = driver.getWindowHandles();
//		List<String> L=new ArrayList<String>(allwindow1);
//		driver.switchTo().window(L.get(1));
//		
//			Frame:
//			index:	driver.switchTo().frame(1);
//			ID:     driver.switchTo().frame("IF1");
//			Name:   driver.switchTo().frame("frame1");
//			webelement:driver.switchTo().frame(f1);
			
	}

}
