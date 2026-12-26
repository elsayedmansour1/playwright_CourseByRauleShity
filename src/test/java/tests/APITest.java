package tests;



import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;
import org.testng.Assert;

// import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class APITest {
    @Test
    public void e2eApiTest()
    {
        //Login
        HashMap<Object,Object> loginPlayload = new HashMap<>();
        loginPlayload.put("email", "elsayedmansour1221@gmail.com");
        loginPlayload.put("password", "XygX300#");

        Playwright playwright = Playwright.create();
        APIRequestContext request = playwright.request().newContext();
        APIResponse apiResponse = request.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                        RequestOptions.create().setData(loginPlayload));
        String token = JsonPath.read(apiResponse.text(), "$.token");

        System.out.println(token);
        /*****************************************************************/
        
        //Create event
        HashMap<Object,Object> payload = new HashMap<>();
        payload.put("title", "api test playwright");
        payload.put("description", "test");
        payload.put("category", "Conference");
        payload.put("venue", "venue");
        payload.put("city", "Giza");
        payload.put("eventDate", "2027-12-13T14:27:00.000Z");
        payload.put("price", 100);
        payload.put("totalSeats", 100);
        // https://api.eventhub.rahulshettyacademy.com/api/events
        APIResponse createEventResponse = request.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                                                    RequestOptions.create()
                                                        .setHeader("Authorization", "Bearer "+ token)
                                                        .setData(payload));
                                                       
        Assert.assertTrue(createEventResponse.ok(),"create Event API should succeed"); 
        Integer eventID = JsonPath.read(createEventResponse.text(), "$.data.id");
        System.out.println("eventid: " +eventID);   
        /*****************************************************************/

        //Get ALL Events
        APIResponse getEvents = request.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                                        RequestOptions.create().setHeader("Authorization", "Bearer "+ token));
        // System.out.println(getEvents.text());
        List<Integer> eventIDs = JsonPath.read(getEvents.text(),"$.data[*].id");
        System.out.println(eventIDs);
        Assert.assertTrue(eventIDs.contains(eventID));
        /*****************************************************************/

        //Delete the last created Event
        APIResponse deleteEvent = request.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+eventID,
            RequestOptions.create().setHeader("Authorization", "Bearer "+ token));
        System.out.println(deleteEvent.status());
        /*****************************************************************/

        //Get ALL Events
        getEvents = request.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                                        RequestOptions.create().setHeader("Authorization", "Bearer "+ token));
        // System.out.println(getEvents.text());
        eventIDs = JsonPath.read(getEvents.text(),"$.data[*].id");
        System.out.println(eventIDs);
        Assert.assertFalse(eventIDs.contains(eventID));
        
    }
}    
