/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package test.beans;

import javax.enterprise.context.RequestScoped;
import javax.enterprise.event.Observes;
import javax.enterprise.event.Reception;

@RequestScoped
public class TestEventConditionalObserver {
    public static int documentCreatedEvent = 0;
    public static int documentUpdatedEvent = 0;
    public static int documentAnyEvents = 0;
    public static int documentApprovedEvents = 0;

    public void onDocumentCreate(@Observes(notifyObserver=Reception.IF_EXISTS) @Created Document d) {
        System.out.println("TestEventObserver:onDocumentCreate");
        documentCreatedEvent++;
    }

    public void onAnyDocumentEvent(@Observes Document d) {
        System.out.println("TestEventObserver:onAnyDocumentUpdatedEvent");
        documentAnyEvents++;
    }

    public void afterDocumentUpdate(@Observes @Updated Document d) {
        System.out.println("TestEventObserver:afterDocumentUpdate");
        documentUpdatedEvent++;
    }
    
    public void onDocumentUpdatedAndApproved(
            @Observes @Updated @Approved Document d){
        System.out.println("TestEventObserver:updated and approved");
        documentApprovedEvents++;
        
    }

}
