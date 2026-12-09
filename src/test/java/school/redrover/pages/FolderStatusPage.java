package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

import java.util.List;

public class FolderStatusPage extends BasePage {

    private final By configureButton = By.xpath("//a[contains(@href, '/configure')]");
    private final By item = By.cssSelector(".jenkins-table__link > span:first-child");
    private final By clickNewItem = By.xpath("//a[contains(@href, '/newJob')]");
    private final By deleteButton = By.xpath("//a[contains(@data-title, 'Delete Folder')]");
    private final By deleteConfirmation = By.xpath("//button[contains(@data-id, 'ok')]");

    //private final By renameButton = By.xpath("//a[contains(@href, '/confirm-rename')]");
    @FindBy(xpath = "//a[contains(@href, '/confirm-rename')]")
    private WebElement renameButton;

    public FolderStatusPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
    }

    public String getDescription() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.id("view-message"))).getText();
    }

    public FolderConfigurationPage clickConfigure() {
        getWait5().until(ExpectedConditions.elementToBeClickable(configureButton)).click();

        return new FolderConfigurationPage(getDriver());
    }

    public RenamePage clickRename() {
        getWait5().until(ExpectedConditions.elementToBeClickable(renameButton)).click();

        return new RenamePage(getDriver());
    }

    public FolderStatusPage clickDelete() {
        getWait5().until(ExpectedConditions.elementToBeClickable(deleteButton)).click();

        return this;
    }

    public NewItemPage clickNewItem() {
        getWait5().until(ExpectedConditions.elementToBeClickable(clickNewItem)).click();

        return new NewItemPage(getDriver());
    }
    public List<String> getItemNames() {
        return getWait5().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(item))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public HomePage confirmDelete() {
        getWait5().until(ExpectedConditions.elementToBeClickable(deleteConfirmation)).click();
        getWait5().until(ExpectedConditions.not(ExpectedConditions.urlContains("/job/")));

        return new HomePage(getDriver());
    }
}
