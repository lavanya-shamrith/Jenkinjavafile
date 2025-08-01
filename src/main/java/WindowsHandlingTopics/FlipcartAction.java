package WindowsHandlingTopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class FlipcartAction {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();


//hower performance:
        Actions actions=new Actions(driver);
        actions.moveToElement(driver.findElement(By.xpath("//div[@class='H6-NpN _3N4_BX']"))).build().perform();


            }
        }



