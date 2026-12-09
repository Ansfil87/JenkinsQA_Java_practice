package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class RenamePage extends BasePage {

    private final By renameField = By.name("newName");
    private final By renameButton = By.name("Submit");

    public RenamePage(WebDriver driver) {
        super(driver);
    }

    public RenamePage clearAndSendName(String rename) {
        WebElement field = getWait5().until(ExpectedConditions.elementToBeClickable(renameField));
        field.clear();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), rename, Keys.TAB);

        return this;
    }

    public FolderStatusPage clickButtonRename() {
        getWait5().until(ExpectedConditions.elementToBeClickable(renameButton)).click();
        getWait5().until(ExpectedConditions.not(ExpectedConditions.urlContains("confirm-rename")));

        return new FolderStatusPage(getDriver());
    }

    public String getErrorMessage() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.className("warning"))).getText();
    }

}
