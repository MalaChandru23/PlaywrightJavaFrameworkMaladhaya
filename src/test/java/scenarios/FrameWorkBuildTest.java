package scenarios;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class FrameWorkBuildTest extends BaseTest {

    @Test
    public void DemoTest()
    {
        LoginPage logincheck = new LoginPage (page, baseurl);
        logincheck.login();

       //DashboardPage eventcheck =new DashboardPage(page);
//create event:
        String eventtitle ="Dance";
        EventPageInfo createevent =new EventPageInfo(page);
        createevent.goTo();
        createevent.createEvent("Dance",
                "Dance your heart out!",
                "Workshop",
                "Chennai",
                "Jem's Villa",
                "2026-12-23T19:37",
                "1000",
                "300");

        //Step 2: Find newly created event in the events page:

        EventsPage1 eventsPage1 = new EventsPage1(page);
        eventsPage1.gotoEvents();
        eventsPage1.findEventCard(eventtitle);
        Locator targetCard =eventsPage1.findEventCard(eventtitle);
        int seatsNumbeforebooking =eventsPage1.getSeatsCount(targetCard);
        eventsPage1.proceedToBookingEvent(targetCard);
        BookingFormPage bookingFormPage = new BookingFormPage(page);
        String bookingref=bookingFormPage.createbooking("Mala", "yaaa01@gmail.com","9876543210");
        bookingFormPage.viewMyBooking();
        bookingFormPage.verifyBooking(bookingref);
        eventsPage1.gotoEvents();

        eventsPage1.findEventCard(eventtitle);
        Locator targetCardafter =eventsPage1.findEventCard(eventtitle);
        int seatsNumAfterbooking =eventsPage1.getSeatsCount(targetCardafter);
        Assert.assertTrue(seatsNumbeforebooking > seatsNumAfterbooking);







    }

}
