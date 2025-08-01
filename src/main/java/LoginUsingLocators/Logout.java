package LoginUsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.json.JsonOutput;
import org.testng.Assert;

public class Logout {
    public static void main(String[] args)throws  InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.id("inputUsername")).sendKeys("lavanya");
        driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='checkbox-container']//span[1]")).click();
        driver.findElement(By.className("signInBtn")).click();
        Thread.sleep(1000);
        System.out.println(driver.findElement(By.xpath("//div[@class='login-container']//p")).getText());
//        Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']//p")).getText(),"You are successfully logged in");
        driver.findElement(By.cssSelector(".logout-btn")).click();

    }


}
