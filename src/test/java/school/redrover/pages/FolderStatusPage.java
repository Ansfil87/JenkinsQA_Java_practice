package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FolderStatusPage extends BasePage{

    private final By configureButton = By.xpath("//a[contains(@href, '/configure')]");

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
}
