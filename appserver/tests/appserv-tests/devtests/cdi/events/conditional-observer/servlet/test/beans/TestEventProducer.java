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

public class TestEventProducer {
    @Inject Event<Document> docEvent;
    
    public void fireEvents(){
        Document d = new Document("Test");
        docEvent.fire(d); //general fire of a Document related event
        
        //send a created event
        docEvent.select(
                new AnnotationLiteral<Created>(){}).fire(d);
        
        
        d.update();
        //send an updated event
        docEvent.select(
                new AnnotationLiteral<Updated>(){}).fire(d);
        
        //send an updated and approved event
        docEvent.select(new AnnotationLiteral<Updated>(){}, new AnnotationLiteral<Approved>(){}).fire(d);
        
    }

}
