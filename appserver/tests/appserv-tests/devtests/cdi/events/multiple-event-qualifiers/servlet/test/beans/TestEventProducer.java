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
import javax.enterprise.util.AnnotationLiteral;
import javax.inject.Inject;

import com.sun.research.ws.wadl.Doc;

public class TestEventProducer {
    @Inject
    Event<Document> docEvent;

    @Inject @Blog
    Event<Document> blogEvent;
    public void fireEvents() {
        Document d = new Document("Test", true);
        docEvent.fire(d); // general fire of a Document related event

        // send a created event
        docEvent.select(new AnnotationLiteral<Created>() {
        }).fire(d);

        d.update();
        // send an updated blog event
        if (d.isBlog()){
            blogEvent.select(new AnnotationLiteral<Updated>() {}).fire(d);
        }

    }

}
