package SSLCertificate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class DuplicateLink {
    public static void main(String[] args) throws IOException {
        WebDriver  driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
        //we are getting the attribute of Href
         String link=driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute(
        "href");

        // Open HTTP connection to the link


         HttpURLConnection Api=(HttpURLConnection)new URL(link).openConnection();
        Api.setRequestMethod("Get");//we
        Api.connect();
//ResponseCode:
          int responseCode = Api.getResponseCode();
           System.out.println("Response Code: " + responseCode);

    }
}
