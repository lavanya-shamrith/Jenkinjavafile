package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
    public static void main(String[] args)throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //launch url
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();

        //Switch Window Example:
        //driver.findElement(By.xpath("//button[@id='openwindow']")).click();
        //Switch Tab Example:
        driver.findElement(By.xpath("//div//a[@class='btn-style class1 class2']")).click();
//switch to alert example:
        //enter your name:
        //driver.findElement(By.id("//div//input[@class='inputs']")).sendKeys("lavanya");
//        driver.findElement(By.cssSelector("input[class='inputs']")).sendKeys("lavanya");
//        //Alertoption
//        Thread.sleep(2000);
//        driver.findElement(By.id("alertbtn")).click();

        //driver.findElement(By.id("confirmbtn")).click();
       // driver.quit();


    }
}
