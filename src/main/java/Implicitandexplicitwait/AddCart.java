package Implicitandexplicitwait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AddCart {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);//it take 5 sec for all the line
//Explicit wait-webdriverwait:
        //WebDriverWait  dd= new WebDriverWait(driver, Duration.ofSeconds(5));//
        //array of product
        String[] product = {"Brocolli", "Cucumber", "Cauliflower", "Beetroot", "Carrot"}; //getting the products in array as we are not gonna give products manually
        int j = 0; //this is called to inn
        List<WebElement> allitems = driver.findElements(By.cssSelector("h4.product-name"));//<h4 class="product-name">Brocolli - 1 Kg</h4>
//selecting multiple product we must use loop
        for (int i = 0; i < allitems.size(); i++) { //getting the product
            String[] name = allitems.get(i).getText().split("-");//get(i) get one productfrom list of product
            String veggies = name[0].trim();//when split is used trim should be used

            //converting array  to arraylistlist;
            List productlist = Arrays.asList(product);
            Thread.sleep(2000);
            if (productlist.contains(veggies)) {//
                j++;
                driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
                if (j == 4) {  //this is for break iif the j condition satisfy.
                    break;
                }
            }
        }

        driver.findElement(By.xpath("//a//img[@src='https://rahulshettyacademy.com/seleniumPractise/images/bag.png']")).click();

        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();

        driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");

       driver.findElement(By.className("promoBtn")).click();
//Explicit waits
       // dd.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
        System.out.println( driver.findElement(By.className("promoInfo")).getText());

       driver.findElement(By.xpath("//button[text()='Place Order']")).click();
//selecting country:

//       WebElement mycountry=driver.findElement(By.xpath("//div//select[@style='width: 200px;']"));
//
//        Select country=new Select(mycountry);
//        country.selectByVisibleText("Anguilla");
//
//        driver.findElement(By.className("chkAgree")).click();
//        driver.findElement(By.xpath("//button[text()='Proceed']")).click();



    }

}


