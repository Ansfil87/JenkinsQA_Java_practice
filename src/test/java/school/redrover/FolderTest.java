package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.FolderConfigurationPage;
import school.redrover.pages.FolderStatusPage;
import school.redrover.pages.HomePage;

import java.util.List;

public class FolderTest extends BaseTest {

    private static final String FOLDER_NAME = "My Folder";
    private static final String PARENT_FOLDER_NAME = "Parent";
    private static final String CHILD_FOLDER_NAME = "Child";
    private static final String DISPLAY_NAME = "My new folder";
    private static final String DESCRIPTION = "My new folder description";
    private static final String NEW_DESCRIPTION = "New description";
    private static final String RENAMED_FOLDER_NAME = "Renamed folder";

    @Test
    public void testCreate() {
        String folderName = new HomePage(getDriver())
                .clickNewItem()
                .sendName(FOLDER_NAME)
                .selectFolder()
                .clickOk(new FolderConfigurationPage(getDriver()))
                .clickSave()
                .goToHomePage()
                .getFirstProjectName();

        Assert.assertEquals(folderName, FOLDER_NAME);
    }

    @Test
    public void testDisplayNameAndDescription() {
        FolderStatusPage folderPage = new HomePage(getDriver())
                .clickNewItem()
                .sendName(FOLDER_NAME)
                .selectFolder()
                .clickOk(new FolderConfigurationPage(getDriver()))
                .sendDisplayName(DISPLAY_NAME)
                .sendDescription(DESCRIPTION)
                .clickSave();

        Assert.assertEquals(folderPage.getHeading(), DISPLAY_NAME);
        Assert.assertEquals(folderPage.getDescription(), DESCRIPTION);
    }

    @Test(dependsOnMethods = "testDisplayNameAndDescription")
    public void testApplyShowsSavedNotification() {
        String notificationText = new HomePage(getDriver())
                .clickFolder(DISPLAY_NAME)
                .clickConfigure()
                .sendDescription(NEW_DESCRIPTION)
                .clickApply()
                .getNotificationText();

        Assert.assertEquals(notificationText, "Saved");
    }

    @Test(dependsOnMethods = "testCreate")
    public void testRenameFolder() {
        FolderStatusPage renameFolder = new HomePage(getDriver())
                .clickFolder(FOLDER_NAME)
                .clickRename()
                .clearAndSendName(RENAMED_FOLDER_NAME)
                .clickButtonRename();

        Assert.assertEquals(renameFolder.getHeading(), RENAMED_FOLDER_NAME);
    }


    @Test(dependsOnMethods = {"testCreate", "testRenameFolder"})
    public void testRenameToSameName() {
        String errorMessage = new HomePage(getDriver())
                .clickFolder(RENAMED_FOLDER_NAME)
                .clickRename()
                .clearAndSendName(RENAMED_FOLDER_NAME)
                .getErrorMessage();

        Assert.assertEquals(errorMessage, "The new name is the same as the current name.");
    }

    @Test
    public void testParentFolder() {
        List<String> itemsInParent = new HomePage(getDriver())
                .clickNewItem()
                .sendName(PARENT_FOLDER_NAME)
                .selectFolder()
                .clickOk(new FolderConfigurationPage(getDriver()))
                .clickSave()
                .clickNewItem()
                .sendName(CHILD_FOLDER_NAME)
                .selectFolder()
                .clickOk(new FolderConfigurationPage(getDriver()))
                .clickSave()
                .goToHomePage()
                .clickFolder(PARENT_FOLDER_NAME)
                .getItemNames();

        List<String> itemsOnHome = new FolderStatusPage(getDriver())
                .goToHomePage()
                .getItemNames();

        Assert.assertTrue(itemsInParent.contains(CHILD_FOLDER_NAME));
        Assert.assertFalse(itemsOnHome.contains(CHILD_FOLDER_NAME));
    }

    @Test(dependsOnMethods = {"testCreate", "testRenameFolder", "testRenameToSameName"})
    public void testDelete() {
        HomePage pageTitle = new HomePage(getDriver())
                .clickFolder(RENAMED_FOLDER_NAME)
                .clickDelete()
                .confirmDelete();

        Assert.assertEquals(pageTitle.getPageTitle(), "Welcome to Jenkins!");

    }

}
