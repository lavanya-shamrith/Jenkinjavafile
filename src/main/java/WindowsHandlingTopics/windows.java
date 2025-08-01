package WindowsHandlingTopics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windows {
    public static void main(String[] args)throws InterruptedException  {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(1000);
        driver.manage().window().minimize();
        Thread.sleep(1000);
        driver.manage().window().fullscreen();
        driver.navigate().to("https://www.amazon.in/");
        Thread.sleep(1000);
        driver.navigate().forward();
        driver.navigate().back();
        Thread.sleep(1000);
        driver.navigate().refresh();
        Thread.sleep(3000);
       // driver.wait(1000);
        System.out.println(driver.getCurrentUrl());
        driver.close();
    }


}
