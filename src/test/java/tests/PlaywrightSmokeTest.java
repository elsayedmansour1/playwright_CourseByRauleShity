package tests;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Locator.FilterOptions;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
// import static org.testng.Assert.assertEquals;

public class PlaywrightSmokeTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod  
    public void setup(){
        System.out.println("Starting of the tests");
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        page = browser.newPage();
        page.setDefaultTimeout(15000);
        PlaywrightAssertions.setDefaultAssertionTimeout(10000);
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
    }

    public int getAvailableSeats(Locator locator) {
        String allAvailableSeats = locator.getByText("seats").innerText();
        int numOfAvailableSeats = Integer.parseInt(allAvailableSeats.split(" ")[0]);
        System.out.println(numOfAvailableSeats);
        return numOfAvailableSeats;
    }
    
    @Test
    public void loadingLoginPage() {
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        //fullfill the needed paramater to login
        page.getByLabel("Email").fill("elsayedmansour1221@gmail.com");
        page.getByLabel("Password").fill("XygX300#",new Locator.FillOptions().setTimeout(1000));
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign in")).click();
        Locator locator = page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Browse Events →"));
        
        assertThat(locator).isVisible();
        
        //create new event and fullfill it with the needed paramters
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.locator("#event-title-input").fill("elsayed Summit Event");
        page.getByPlaceholder("Describe the event…").fill("in this event we will discuss what i'm currently learn about playwright");
        page.getByLabel("Category").selectOption("Workshop");
        page.getByLabel("City").fill("Elgamalia");
        page.getByLabel("Venue").fill("beside the bank of egpyt");
        page.getByLabel("Event Date & Time").fill("2027-12-24T16:00");
        page.getByLabel("Price ($)").fill("100");
        page.locator("#total-seats").fill("200");
        page.getByRole(AriaRole.BUTTON , new Page.GetByRoleOptions().setName("+ Add Event")).click();
        // make sure the event got created successfully

        Locator seccussNotification = page.getByText("Event created!");
        assertThat(seccussNotification).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000));

        //make sure the new event got added to the events hub
        page.locator("#nav-events").click();
        Locator allEventsLocators = page.getByTestId("event-card");
        Locator elsayedEvent = allEventsLocators.filter(new Locator.FilterOptions().setHasText("elsayed Summit Event"));
        assertThat(elsayedEvent).isVisible();
        int availableSeatsBeforeBooking = getAvailableSeats(elsayedEvent);
        // test-4 we want to test the booking feature
        // 1-click on booking button
        elsayedEvent.locator("#book-now-btn").click();
        // 2-choose the number of tickets
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+")).click();
        // 3-enter the name
        page.locator("#customerName").fill("huda mohamed abdel halim");
        // 4-enter the email
        page.getByPlaceholder("you@email.com").fill("huda@gmail.com");
        // 5-enter the mobile phone
        page.locator("#phone").fill("01010152025");
        // 6-click on confirm Booking
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        //assert on the booking done correctly
        Locator confirmationLocator = page.getByText("Booking Confirmed! 🎉");
        assertThat(confirmationLocator).isVisible();

        //assert on the new booking got added to my booking page
        String bookingRef = page.locator(".booking-ref").innerText();
        System.out.println(bookingRef);
            //click on view my Booking
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();   
            //gather all booking references for all booking tickets 
        Locator AllBookingRef = page.locator(".booking-ref");
        Locator lastBookingRefLocator = AllBookingRef.filter(new FilterOptions().setHasText(bookingRef));
        assertThat(lastBookingRefLocator).isVisible();

        //assert on the remaining available seats decreate by the number of reserved tickets
        page.locator("#nav-events").click();
        page.waitForTimeout(1000);
        allEventsLocators = page.getByTestId("event-card");
        elsayedEvent = allEventsLocators.filter(new Locator.FilterOptions().setHasText("elsayed Summit Event"));
        int availableSeatsAfterBooking = getAvailableSeats(elsayedEvent);

        assertEquals(availableSeatsBeforeBooking, availableSeatsAfterBooking+2);


    }

    // @Test
    // void enterSignIn(){

    // }
}
