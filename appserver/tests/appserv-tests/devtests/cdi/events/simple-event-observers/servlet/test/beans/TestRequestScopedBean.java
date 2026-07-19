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

import javax.enterprise.event.Event;
import javax.inject.Inject;

public class TestRequestScopedBean {
    @Inject @Created Event<Document> docCreatedEvent;
    @Inject @Updated Event<Document> docUpdatedEvent;
    
    public void fireEvents(){
        Document d = new Document("Test");
        docCreatedEvent.fire(d);
        d.update();
        docUpdatedEvent.fire(d);
    }

}
