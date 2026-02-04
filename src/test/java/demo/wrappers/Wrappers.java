package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void searchResult(ChromeDriver driver,String searchValue){
    WebElement searchResult=driver.findElement(By.xpath("//input[@name='q']"));
    searchResult.sendKeys(searchValue);
    searchResult.submit();
    }

    public static void getNProduct(ChromeDriver driver,List<WebElement>list,int n){
        List<Double> numList=new ArrayList<>();
        Map<Double,String> sortedMap=new HashMap<>();
        for(WebElement parentEle:list){
           WebElement childReviewCount=parentEle.findElement(By.xpath(".//div//span[2]"));
           WebElement product=parentEle.findElement(By.xpath(".//a[2]"));
           WebElement childImg=parentEle.findElement(By.xpath(".//a[1]"));
           String imageUrl=childImg.getAttribute("href");
           String productText=product.getText();
           String strText=childReviewCount.getText();
           String strText1=strText.replaceAll("[(),]","");
           double actualNum=Double.parseDouble(strText1);
           sortedMap.put(actualNum,"Product Name===>"+productText+"Image Url===>"+imageUrl);
           numList.add(actualNum);
        }
        Collections.sort(numList,Collections.reverseOrder());
        System.out.println(numList);
        for(int i=0;i<n;i++){
          Double num=numList.get(i);
          System.out.println(i+1+".["+num+"]"+sortedMap.get(num));
        }
    }
}
