package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage1 {
Page page;

    public EventsPage1(Page page) {
        this.page = page;
    }

    public void gotoEvents() {
        page.locator("#nav-events").click();
        page.waitForTimeout(5000);
    }

    public Locator waitForEventstoload(){
        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();
        return eventCards;

    }
    public Locator findEventCard(String titleCard)
        {
            Locator eventCards = waitForEventstoload();
            Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText("Dance"));
            assertThat(targetCard).isVisible();
            return targetCard;

        }

        public int getSeatsCount(Locator targetCard)
        {
            String seatsTextBeforeBooking = targetCard.getByText("seats").innerText();
            System.out.println(seatsTextBeforeBooking);
            return Integer.parseInt(seatsTextBeforeBooking.split(" ")[0]);

        }

        public BookingFormPage proceedToBookingEvent(Locator targetCard)
        {
            targetCard.getByTestId("book-now-btn").click();
            return new BookingFormPage(page);
        }

}
