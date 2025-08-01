package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UpdateDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        // WebElement selectDropdown= driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        //2.update dropdown

        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000);

        //for adult
        for (int i = 1; i < 5; i++) {
            driver.findElement(By.id("hrefIncAdt")).click();
        }

//for children
        for (int i = 1; i < 2; i++) {
            driver.findElement(By.id("hrefIncChd")).click();

        }
        driver.findElement(By.id("btnclosepaxoption")).click();
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

    }
}

    //one way of printing manytime or give in looping way.
//        driver.findElement(By.id("hrefIncAdt")).click();
//        driver.findElement(By.id("hrefIncAdt")).click();



