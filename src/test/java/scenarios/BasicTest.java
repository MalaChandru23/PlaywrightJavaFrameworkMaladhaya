package scenarios;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class BasicTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp()
    {
        playwright = Playwright.create();
        browser =playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page= browser.newPage();
        page.setDefaultTimeout(8000);
        page.navigate("https://eventhub.rahulshettyacademy.com");
    }
    @Test
    public void DemoTest()
    {

        System.out.println(page.title());


        //to check whether the page has the title:
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        //To login:
        //page.getByLabel("Email").fill("malachandru16@gmail.com");
        page.getByPlaceholder("you@email.com").fill("malachandru16@gmail.com");
        page.getByLabel("Password").fill("D@ddylove23");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();

        //To check whether the option is available:
        assertThat(page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        //To create event:
        page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("View all →")).click();
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Add New Event")).click();
        page.getByLabel("Title").fill("Dance");
        page.getByPlaceholder("Describe the event…").fill("Dance your heart out!");
        page.getByRole(AriaRole.COMBOBOX,new Page.GetByRoleOptions().setName("Category")).selectOption("Workshop");
        page.getByLabel("City").fill("Chennai");
        page.getByLabel("Venue").fill("Jem's Villa");
        page.getByLabel("Event Date & Time").fill("2026-12-23T19:37");
        page.getByLabel("Price ($)").fill("1000");
        page.getByLabel("Total Seats").fill("300");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("+ Add Event")).click();

        //To view the Run:
        page.waitForTimeout(3000);

        //to check whether event is created or not:

        assertThat(page.getByText("Event created")).isVisible();

        //to find the created event on the events page:
        page.locator("#nav-events").click();
        Locator eventCards = page.getByTestId("event-card");
        System.out.println(eventCards.count());

        //visibilty of the card which we have added
        Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText("Dance"));
        assertThat(targetCard).isVisible();

        //to book events:
        String seatsTextBeforeBooking = targetCard.getByText("seats").innerText();
        System.out.println(seatsTextBeforeBooking);
        int seatsNumbeforebooking =Integer.parseInt(seatsTextBeforeBooking.split(" ")[0]);
        System.out.println(seatsNumbeforebooking);

        targetCard.getByTestId("book-now-btn").click();


        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("+")).click();
        page.getByLabel("Full Name").fill("Mala Chandru");
        page.getByLabel("Email").fill("malachandru16@gmail.com");
        page.getByLabel("Phone Number").fill("+91 9952979937");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        //confirm the booking
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingref = page.locator(".booking-ref").innerText();
        System.out.println(bookingref);
        page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("View My Bookings")).click();

        //to verify the booking
        Locator bookingCards= page.getByTestId("booking-card");
        Locator targetBookingCard =bookingCards.filter(new Locator.FilterOptions().setHasText(bookingref));
        assertThat(targetBookingCard).isVisible();

        //seat count check:
        page.locator("#nav-events").click();
        page.waitForTimeout(5000);
        Locator eventCardsAfterBooking = page.getByTestId("event-card");
        Locator targetCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("Dance"));
        String seatsTextAfterBooking= targetCardAfterBooking.getByText("seats").innerText();
        System.out.println(seatsTextAfterBooking);
       //After booking-before booking:
        int seatsNumAfterbooking =Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);
        System.out.println(seatsNumAfterbooking);

        Assert.assertTrue(seatsNumbeforebooking > seatsNumAfterbooking);








    }

}
