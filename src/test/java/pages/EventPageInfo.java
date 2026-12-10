package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventPageInfo {
    Page page;

    public EventPageInfo(Page page){

        this.page =page;
    }
    public void goTo()
    {
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.waitForTimeout(3000);
    }
    public void createEvent(String title, String description, String category, String city, String venue, String date, String price, String numofseats)
    {
        page.getByLabel("Title").fill(title);
        page.getByPlaceholder("Describe the event…").fill(description);
        page.getByRole(AriaRole.COMBOBOX,new Page.GetByRoleOptions().setName("Category")).selectOption(category);
        page.getByLabel("City").fill(city);
        page.getByLabel("Venue").fill(venue);
        page.getByLabel("Event Date & Time").fill(date);
        page.getByLabel("Price ($)").fill(price);
        page.getByLabel("Total Seats").fill(numofseats);
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("+ Add Event")).click();
        assertThat(page.getByText("Event created")).isVisible();

    }
}
