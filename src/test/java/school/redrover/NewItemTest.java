package school.redrover;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.FolderConfigurationPage;
import school.redrover.pages.HomePage;
import school.redrover.pages.NewItemPage;

public class NewItemTest extends BaseTest {

    private static final String FOLDER_NAME = "My Folder";

    @Test
    public void testEmptyName() {
        NewItemPage isEnable = new HomePage(getDriver())
                .clickNewItem()
                .selectFolder();

        Assert.assertFalse(isEnable.isOkButtonEnabled());
        Assert.assertEquals(isEnable.getNameErrorText(), "» This field cannot be empty, please enter a valid name");
    }

    @Test
    public void testDuplicateName() {
        NewItemPage newItemPage = new HomePage(getDriver())
                .clickNewItem()
                .sendName(FOLDER_NAME)
                .selectFolder()
                .clickOk(new FolderConfigurationPage(getDriver()))
                .clickSave()
                .goToHomePage()
                .clickNewItem()
                .sendName(FOLDER_NAME);

        Assert.assertEquals(newItemPage.getNameInvalidText(), "» A job already exists with the name ‘" + FOLDER_NAME + "’");
    }

    @DataProvider
    public Object[][] invalidCharacters() {
        return new Object[][] {
                {"!"}, {"@"}, {"#"}, {"$"}, {"%"}, {"&"}, {"*"}, {"?"}
        };
    }

    @Test(dataProvider = "invalidCharacters")
    public void testInvalidCharacters(String character) {
        NewItemPage newItemPage = new HomePage(getDriver())
                .clickNewItem()
                .sendName("My" + character + "Folder");

        Assert.assertEquals(newItemPage.getNameInvalidText(), "» ‘" + character + "’ is an unsafe character");
    }

}
