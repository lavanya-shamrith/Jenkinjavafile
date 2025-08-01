package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        // to open url
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();

driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//from
driver.findElement(By.xpath("//a[@value='CJB']")).click();
driver.findElement(By.xpath(""));
//driver.findElement(By.cssSelector("a[value='DEL']")).click();
    }
}