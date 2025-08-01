package practiseswebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GreenkartPractices {
    public static void main(String[] args)throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
       // increment
        driver.findElement(By.xpath("//div//a[@class='increment']")).click();
        driver.findElement(By.xpath("//button[text()='ADD TO CART']")).click();
        driver.findElement(By.xpath("//a//img[@src='https://rahulshettyacademy.com/seleniumPractise/images/bag.png']")).click();
        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();




// select country in dropdown
       WebElement ff=driver.findElement(By.xpath("//div//select[@style='width: 200px;']"));
        Select dropdown = new Select (ff);//select is a class
        dropdown.selectByVisibleText("Algeria");


        driver.findElement(By.className("chkAgree")).click();
        //proceed
        driver.findElement(By.xpath("//button[text()='Proceed']")).click();


    }
    }

