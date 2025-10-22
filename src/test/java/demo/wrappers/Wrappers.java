package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.testng.Assert;
import java.util.Set;
import java.util.Map;
import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.xml.sax.Locator;

import java.nio.channels.WritableByteChannel;
import java.text.NumberFormat;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void enterTextWrapper(WebDriver driver, By locator, String textToEnter) {
        System.out.println("Sending Keys");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement inputBox = driver.findElement(locator);
            inputBox.clear();
            inputBox.sendKeys(textToEnter);
            inputBox.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            System.out.println("Exception Occured! " + e.getMessage());
        }

    }

    public static void clickOnElementWapper(WebDriver driver, By locator) {
        System.out.println("Clicking");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement clickableElement = driver.findElement(locator);
            clickableElement.click();
        } catch (Exception e) {
            System.out.println("Exception Occured " + e.getMessage());
        }
    }

    // public static boolean searchStarRatingAndPrintCount(WebDriver driver, By
    // locator, double expectedRating) {
    // try {
    // List<WebElement> ratings = driver.findElements(locator);
    // System.out.println("Found ratings count: " + ratings.size());

    // if (ratings.size() == 0) {
    // System.out.println("No elements found for given XPath.");
    // return false;
    // }

    // for (WebElement rating : ratings) {
    // System.out.println("Rating text: " + rating.getText());
    // }

    // // Example logic: check if at least one rating matches the expected value
    // for (WebElement rating : ratings) {
    // String ratingText = rating.getText().trim();
    // if (ratingText.equals(String.valueOf(expectedRating))) {
    // System.out.println("Matched expected rating: " + expectedRating);
    // return true;
    // }
    // }

    // System.out.println("No matching rating found for: " + expectedRating);
    // return false;

    // } catch (Exception e) {
    // e.printStackTrace();
    // return false;
    // }
    // }

    public static Boolean searchStarRatingAndPrintCount(WebDriver driver, By locator, double starRating) {
        int washingMachineCount = 0;
        Boolean success;
        try {
            List<WebElement> starRatingElements = driver.findElements(locator);
            for (WebElement starRatingElement : starRatingElements) {
                if (Double.parseDouble(starRatingElement.getText()) <= starRating) {
                    washingMachineCount++;
                }
            }
            System.out.println("Count of washing machine which has star rating less than or equal to " + starRating
                    + ":" + washingMachineCount);
            success = true;
        } catch (Exception e) {
            System.out.println("Exception Occured! ");
            e.printStackTrace();
            success = false;
        }
        return success;
    }

    public static Boolean printTitleAndDiscountIphone(WebDriver driver, By locator, int discount) {
        Boolean success;
        try {
            HashMap<String, String> iphoneTitleDiscountMap = new HashMap<>(); // title and discount percentage
            List<WebElement> discountPercentageList = driver.findElements(locator);
            for (WebElement productRow : discountPercentageList) {
                String discountPercent = productRow.getText();
                int discountValue = Integer.parseInt(discountPercent.replaceAll("[^\\d]", "")); // [^0-9]
                if (discountValue > discount) {
                    String iphoneTitle = productRow.findElement(By.xpath("./../../../../..//div[@class='KzDlHZ']"))
                            .getText();
                    iphoneTitleDiscountMap.put(discountPercent, iphoneTitle);
                }
            }
            for (Map.Entry<String, String> iphoneTitleDiscounts : iphoneTitleDiscountMap.entrySet()) {
                System.out.println("Iphone discount percentage : " + iphoneTitleDiscounts.getKey() + "and its title :: "
                        + iphoneTitleDiscounts.getValue());
            }
            success = true;
        } catch (Exception e) {
            System.out.println("Exception Ocuured! ");
            e.printStackTrace();
            success = false;
        }
        return success;
    }

    public static Boolean printTitleAndImageUrlOfCoffeeMug(WebDriver driver, By locator) {
        Boolean success;
        try {
            List<WebElement> userReviewElements = driver.findElements(locator);
            Set<Integer> userReviewSet = new HashSet<>();
            for (WebElement userReviewElement : userReviewElements) {
                int userReview = Integer.parseInt(userReviewElement.getText().replaceAll("[^\\d]", ""));
                userReviewSet.add(userReview);
            }
            List<Integer> userReviewCountList = new ArrayList<>(userReviewSet);
            Collections.sort(userReviewCountList, Collections.reverseOrder());
            System.out.println(userReviewCountList);
            NumberFormat numberformat = NumberFormat.getInstance(Locale.US);
            LinkedHashMap<String, String> productDetailsMap = new LinkedHashMap<>();
            for (int i = 0; i < 5; i++) {
                String formattedUserReviewCount = "(" + numberformat.format(userReviewCountList.get(i)) + ")";
                String productTitle = driver.findElement(By.xpath("//div[@class='slAVV4']//span[contains(text(),'"
                        + formattedUserReviewCount + "')]/../../a[@class='wjcEIp']")).getText();
                String productImgURL = driver.findElement(By.xpath("//div[@class='slAVV4']//span[contains(text(),'"
                        + formattedUserReviewCount + "')]/../..//img[@class='DByuf4']")).getAttribute("src");
                String highestReviewCountAndProductTitle = String.valueOf(i + 1) + " highest review count: "
                        + formattedUserReviewCount + " Title: " + productTitle;
                productDetailsMap.put(highestReviewCountAndProductTitle, productImgURL);
            }
            for (Map.Entry<String, String> productDetails : productDetailsMap.entrySet()) {
                System.out.println(productDetails.getKey() + " and product image url: " + productDetails.getValue());
            }
            success = true;
        } catch (Exception e) {
            System.out.println("Exception Occured ");
            e.printStackTrace();
            success = false;
        }
        return success;

    }

}
