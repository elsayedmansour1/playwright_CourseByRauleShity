package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class EventPage {
    Page page;

    private static final String eventPageLocator = "#nav-events";
    private static final String eventCardsLocator = "event-card";
    public EventPage(Page page){
        this.page = page;
    }
    
    public void goTo(){
        page.locator(eventPageLocator).click();
    }

    public Locator waitforEventToLoad(){
        Locator allEventsLocators = page.getByTestId(eventCardsLocator);
        assertThat(allEventsLocators.first()).isVisible();
        return allEventsLocators;
    }

    public Locator findEventCard(String titleCard){
        Locator allEventsLocators = waitforEventToLoad();
        Locator yourEventCard = allEventsLocators.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(yourEventCard).isVisible();
        return yourEventCard;
    }

    public int getSeatsCount(Locator eventCard){
        String allAvailableSeats = eventCard.getByText("seats").innerText();
        int numOfAvailableSeats = Integer.parseInt(allAvailableSeats.split(" ")[0]);
        System.out.println(numOfAvailableSeats);
        return numOfAvailableSeats;
    }

    public BookingFormPage proceedToBooking(Locator eventCard){
        eventCard.locator("#book-now-btn").click();

        BookingFormPage bookingFormPage = new BookingFormPage(page);
        return bookingFormPage;
    }
}
