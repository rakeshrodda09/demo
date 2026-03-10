package com.vbn;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Implement {

    WebDriver driver;

    @BeforeMethod
    public void launch() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void automateGUIElements() throws InterruptedException {

        driver.findElement(By.id("name")).sendKeys("John Doe");
        Thread.sleep(2000);
        driver.findElement(By.id("email")).sendKeys("john@test.com");
        Thread.sleep(2000);
        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.id("textarea")).sendKeys("New York, USA");
        Thread.sleep(2000);
        
        driver.findElement(By.id("male")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("monday")).click();
        driver.findElement(By.id("wednesday")).click();
        driver.findElement(By.id("friday")).click();
        Thread.sleep(2000);

        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("India");
        Thread.sleep(2000);

        Select colors = new Select(driver.findElement(By.id("colors")));
        colors.selectByVisibleText("Blue");
        Thread.sleep(2000);

        Select animals = new Select(driver.findElement(By.id("animals")));
        animals.selectByVisibleText("Cat");
        Thread.sleep(2000);

        driver.findElement(By.id("datepicker")).sendKeys("03/15/2026");
        Thread.sleep(3000);
        //driver.findElement(By.name("SelectedDate")).sendKeys("03/30/2026");
        //Thread.sleep(3000);
        driver.findElement(By.id("txtDate")).click();
        Select month=new Select(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[1]")));
        month.selectByVisibleText("May");
        Thread.sleep(2000);
        Select year=new Select(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[2]")));
        year.selectByValue("2026");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[4]/td[4]/a")).click();
        Thread.sleep(2000);
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('start-date').value='2026-03-10'");
        js.executeScript("document.getElementById('end-date').value='2026-03-15'");
        driver.findElement(By.className("submit-btn")).click();
        Thread.sleep(2000);
        
        WebElement singleFile = driver.findElement(By.id("singleFileInput"));
        singleFile.sendKeys("C:\\Users\\DELL\\OneDrive\\Desktop\\New Text Document.txt");
        driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();
        Thread.sleep(2000);
        
        WebElement multipleFiles=driver.findElement(By.id("multipleFilesInput"));
        //String file1="C:\\Users\\DELL\\Downloads\\Day 19 Q3.docx";
        //String file2="C:\\Users\\DELL\\Downloads\\Day 18 Q2.docx";
        //Thread.sleep(2000);)
		//multipleFiles.sendKeys(file1 + "\n" + file2);
        String files="C:\\Users\\DELL\\Downloads\\Day 19 Q3.docx\nC:\\Users\\DELL\\Downloads\\Day 18 Q2.docx";
        multipleFiles.sendKeys(files);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Upload Multiple Files']")).click();
		Thread.sleep(2000);

        driver.findElement(By.id("alertBtn")).click();
        driver.switchTo().alert().accept();
        Thread.sleep(2000);

        Actions act = new Actions(driver);
        WebElement hover = driver.findElement(By.xpath("//button[text()='Point Me']"));
        act.moveToElement(hover).perform();
        Thread.sleep(2000);
        
        WebElement dblBtn = driver.findElement(By.xpath("//button[text()='Copy Text']"));
        act.doubleClick(dblBtn).perform();
        Thread.sleep(2000);

        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
        act.dragAndDrop(source, target).perform();
        Thread.sleep(4000);

        
        List<WebElement> sliders=driver.findElements(By.xpath("//*[@id=\"slider-range\"]/span"));
        WebElement minSlider=sliders.get(0);
        WebElement maxSlider=sliders.get(1);
        act.dragAndDropBy(minSlider, 40, 0).perform();
        act.dragAndDropBy(maxSlider, -40, 0).perform();
        Thread.sleep(3000);
        
        driver.findElement(By.id("comboBox")).click();
       // Select scroll=new Select(driver.findElement(By.id("comboBox")));
        //scroll.selectByVisibleText("Item 4");
        driver.findElement(By.xpath("//div[text()='Item 4']")).click();
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}
