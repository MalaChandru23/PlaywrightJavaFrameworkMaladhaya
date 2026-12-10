package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {
Page page;


    public BookingFormPage(Page page) {
        this.page =page;
    }

    public String createbooking(String fullname, String email, String phnum)
    {
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("+")).click();
        page.getByLabel("Full Name").fill(fullname);
        page.getByLabel("Email").fill(email);
        page.getByLabel("Phone Number").fill(phnum);
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        //confirm the booking
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        return page.locator(".booking-ref").innerText();

    }

    public void viewMyBooking() {
        page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("View My Bookings")).click();
    }

    public void verifyBooking(String bookingref) {
        Locator bookingCards= page.getByTestId("booking-card");
        Locator targetBookingCard =bookingCards.filter(new Locator.FilterOptions().setHasText(bookingref));
        assertThat(targetBookingCard).isVisible();

    }
}
