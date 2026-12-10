package scenarios;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APIIntro {

    Playwright playwright;

    @Test
    public void e2eApitest()

    {
        HashMap<Object,Object> loginPayload = new HashMap<>();
        loginPayload.put("email","malachandru16@gmail.com");
        loginPayload.put("password","D@ddylove23");


        playwright = Playwright.create();
        APIRequestContext apiRequest =playwright.request().newContext();
        APIResponse apiResponse =apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayload));
        Assert.assertTrue(apiResponse.ok());
        System.out.println(apiResponse);

    String token = JsonPath.read(apiResponse.text(),"$.token");
    System.out.println("Login success" +token);

    //create event
        String eventTitle ="Playwright API Testing";
        HashMap<Object,Object> createEventPayload = new HashMap<>();
        createEventPayload.put("title",eventTitle);
        createEventPayload.put("description","api");
        createEventPayload.put("category","Conference");
        createEventPayload.put("venue","Main road");
        createEventPayload.put("city","Bangalore");
        createEventPayload.put("eventDate","2026-12-25T05:41:00.000Z");
        createEventPayload.put("price",2000);
        createEventPayload.put("totalSeats",200);


        APIResponse eventResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer "+token)
                        .setData(createEventPayload));
        int status = eventResponse.status();
        System.out.println(status);
        Assert.assertTrue(eventResponse.ok(),"Create Event API should succeed");
        int eventID = JsonPath.read(eventResponse.text(),"$.data.id");
        System.out.println("Event created and its ID is "+eventID);

        //get event

        APIResponse retrieveEvents = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam ("page", "1").setQueryParam("limit","12")
                        .setHeader("Authorization", "Bearer "+token));

        Assert.assertTrue(retrieveEvents.ok(),"Event Retrieval API should succeed");
        System.out.println(retrieveEvents.text());

        List<Integer> allEventIds = JsonPath.read(retrieveEvents.text(),"$.data[*].id");
        System.out.println("Event created and its ID is "+allEventIds);

        Assert.assertTrue(allEventIds.contains(eventID), "Created event should appear in events list");

        //delete event

        APIResponse deleteResponse = apiRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/" +eventID,
                RequestOptions.create().setHeader("Authorization", "Bearer "+token));
        Assert.assertTrue(deleteResponse.ok());

        //Verify deletion is success

        APIResponse verifyRes = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam ("page", "1").setQueryParam("limit","12")
                        .setHeader("Authorization", "Bearer "+token));
        Assert.assertTrue(verifyRes.ok(), "Post delete events list call should succeed");

        List<Integer> idsAfterDelete = JsonPath.read(verifyRes.text(),"$.data[*].id");
        System.out.println(idsAfterDelete);
        Assert.assertFalse(idsAfterDelete.contains(eventID));
        System.out.println("Deletion verified ");


    }
    }

