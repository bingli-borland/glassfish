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

public class TestEventConditionalObserver {
    public static int documentAdminUpdatedEvent,
            documentFooUserUpdatedEvent = 0;

    public void afterAdminDocumentUpdate(
            @Observes @Updated(updatedBy = "admin") Document d) {
        System.out.println("TestEventObserver:afterAdminDocumentUpdate");
        documentAdminUpdatedEvent++;
    }

    public void afterFooUserDocumentUpdate(
            @Observes @Updated(updatedBy = "FooUser") Document d) {
        System.out.println("TestEventObserver:afterFooUserDocumentUpdate");
        documentFooUserUpdatedEvent++;
    }

}
