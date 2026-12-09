package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

import java.util.List;


public class HomePage extends BasePage {

    private final By newItem = By.xpath("//a[.//span[normalize-space()='New Item']]");
    private final By item = By.cssSelector(".jenkins-table__link > span:first-child");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public NewItemPage clickNewItem() {
        getWait5().until(ExpectedConditions.elementToBeClickable(newItem)).click();

        return new NewItemPage(getDriver());
    }

    public List<String> getItemNames() {
        return getWait5().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(item))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public String getFirstProjectName() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(item)).getText();
    }

    public FolderStatusPage clickFolder(String name) {
        WebElement folder = getWait5().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@class,'jenkins-table__link')]/span[text()='" + name + "']")));
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", folder);

        getWait5().until(ExpectedConditions.urlContains("/job/"));

        return new FolderStatusPage(getDriver());
    }

    public String getPageTitle() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
    }
}
