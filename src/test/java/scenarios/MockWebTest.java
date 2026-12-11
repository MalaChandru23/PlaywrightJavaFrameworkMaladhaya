package scenarios;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class MockWebTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        page = browser.newPage();
        page.setDefaultTimeout(8000);
        page.navigate("https://eventhub.rahulshettyacademy.com");
    }

    @Test(description = "sandbox banner is shown when 6 events are returned")
    public void DemoTest() {

        System.out.println(page.title());


        //to check whether the page has the title:
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        //To login:
        //page.getByLabel("Email").fill("malachandru16@gmail.com");
        page.getByPlaceholder("you@email.com").fill("malachandru16@gmail.com");
        page.getByLabel("Password").fill("D@ddylove23");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

        //To check whether the option is available:
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        //Step 1-Create event from admin page
        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("src/main/resources/events_6.json"))
        ));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(7000);

        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();

        Assert.assertEquals(eventCards.count(), 6);
        assertThat(page.locator(".mx-1").first()).isVisible();

        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("src/main/resources/events_4.json"))
        ));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(7000);

        Locator eventCards1 = page.getByTestId("event-card");
        assertThat(eventCards1.first()).isVisible();

        Assert.assertEquals(eventCards1.count(), 4);
        assertThat(page.locator(".mx-1").first()).isHidden();
    }

        @Test
                public void routeResumeTest() {
            page.getByPlaceholder("you@email.com").fill("malachandru16@gmail.com");
            page.getByLabel("Password").fill("D@ddylove23");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

            //To check whether the option is available:
            assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();



            //route.resume

        page.getByTestId("nav-bookings").click();
        assertThat(page.getByTestId("booking-card").first()).isVisible();

        page.route("**/api/bookings**",route -> route.resume(
                new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/72118")
        ));
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("View Details")).first().click();

        assertThat(page.getByText("Booking not found")).isVisible();


    }
}
