package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class NewItemPage extends BasePage {

    private final By nameField = By.id("name");
    private final By folderType = By.cssSelector(".com_cloudbees_hudson_plugins_folder_Folder");
    private final By okButton = By.id("ok-button");
    private final By itemnameRequired = By.id("itemname-required");
    private final By itemnameInvalid = By.id("itemname-invalid");

    public NewItemPage(WebDriver driver) {
        super(driver);
    }

    public NewItemPage sendName(String itemName) {
        getWait5().until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(itemName, Keys.TAB);

        return this;
    }

    public NewItemPage selectFolder() {
        getWait5().until(ExpectedConditions.elementToBeClickable(folderType)).click();

        return this;
    }

    public <T extends BasePage> T clickOk(T nextPage) {
        getWait5().until(ExpectedConditions.elementToBeClickable(okButton )).click();

        return nextPage;
    }

    public String getNameErrorText() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(itemnameRequired)).getText();
    }

    public String getNameInvalidText() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(itemnameInvalid)).getText();
    }

    public boolean isOkButtonEnabled() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(okButton)).isEnabled();
    }
}
