package scenarios;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class MoreUIValidation {

    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod(alwaysRun = true)

    public void  setUp()
    {
        playwright =Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        //Chrome-incognito
        context = browser.newContext();
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        page = context.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");
    }

    @AfterMethod
    public void tearDown()
    {
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }
@Test(groups ={"smoke"})

    public void ChildWindowHandle() {
        Locator blinkingTexts = page.locator(".blinkingText");
        Page newPage =context.waitForPage(()-> blinkingTexts.first().click());
        newPage.waitForLoadState();
        String childText = newPage.locator(".red").textContent();
        String emailId = childText.split("at ")[1].split(" ")[0];
        System.out.println(emailId);
        page.getByLabel("Username").fill(emailId);
        String input= page.getByLabel("Username").inputValue();
        System.out.println(input);
    }

    @Test
    public void UIControls()
    {
Locator UserRDButton = page.getByRole(AriaRole.RADIO,new Page.GetByRoleOptions().setName("User"));
UserRDButton.click();
page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Okay")).click();
        Assert.assertTrue(UserRDButton.isChecked());

        Locator checkBoxTerms = page.getByRole(AriaRole.CHECKBOX,new Page.GetByRoleOptions().setName("I Agree to the "));
        checkBoxTerms.check();
        Assert.assertTrue(checkBoxTerms.isChecked());
        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");

    }
}
