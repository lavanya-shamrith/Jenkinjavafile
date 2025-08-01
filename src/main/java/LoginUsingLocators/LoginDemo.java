package LoginUsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginDemo {
    public static void main(String[] args)throws InterruptedException {
        //Class
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        //finding elements in the web
        driver.findElement(By.id("inputUsername")).sendKeys("lavanya");
        driver.findElement(By.name("inputPassword")).sendKeys("shamrith06");
        driver.findElement(By.className("signInBtn")).click();
        Thread.sleep(2000);  //throws
        System.out.println(driver.findElement(By.className("error")).getText());


       // driver.findElement(By.className("error")).getText();  //to capture the error message
        driver.findElement(By.linkText("Forgot your password?")).click();
        //finding element using xpath
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("parthi");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("lavanyaraja131@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9345678989");
        driver.findElement(By.className("reset-pwd-btn")).click();
       // System.out.println(driver.getTitle());
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.className("infoMsg")).getText());
        driver.findElement(By.className("go-to-login-btn")).click();
       driver.findElement(By.id("inputUsername")).sendKeys("lavanya");
       driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
       Thread.sleep(2000);
       driver.findElement(By.xpath("//div[@class='checkbox-container']//span[1]")).click();
       driver.findElement(By.className("signInBtn")).click();
        Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']//p")),"You are successfully logged in");

    }
}


//rahulshettyacademy