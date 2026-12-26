package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;

public class AdminEventsPage {
    Page page;
    private static final String titleLocator = "#event-title-input";
    private static final String descriptionLocator = "Describe the event…";
    private static final String categoryLocator = "Category";
    private static final String cityLocator = "City";
    private static final String venueLocator = "Venue";
    private static final String dateTimeLocator = "Event Date & Time";
    private static final String priceLocator = "Price ($)";
    private static final String seatsLocator = "#total-seats";
    private static final String addEventLocator = "+ Add Event";
    private static final String eventCreatedLocator = "Event created!";

    public AdminEventsPage(Page page){
        this.page = page;
    }

    public void goTo(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }
    public void createNewEvent(String title, String description, String category, String city, String venue, String datetime, String price, String seats) {
        //create new event and fullfill it with the needed paramters
        page.locator(titleLocator).fill(title);
        page.getByPlaceholder(descriptionLocator).fill(description);
        page.getByLabel(categoryLocator).selectOption(category);
        page.getByLabel(cityLocator).fill(city);
        page.getByLabel(venueLocator).fill(venue);
        page.getByLabel(dateTimeLocator).fill(datetime);
        page.getByLabel(priceLocator).fill(price);
        page.locator(seatsLocator).fill(seats);
        page.getByRole(AriaRole.BUTTON , new Page.GetByRoleOptions().setName(addEventLocator)).click();

        assertThat(page.getByText(eventCreatedLocator)).isVisible();
    }

}
