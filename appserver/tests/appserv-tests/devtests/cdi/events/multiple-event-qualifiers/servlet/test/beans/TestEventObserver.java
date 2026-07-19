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

import javax.enterprise.event.Observes;

public class TestEventObserver {
    public static int documentAfterBlogUpdate;
    public static int documentAfterDocumentUpdate;
    public static int documentOnAnyBlogEvent;
    public static int documentOnAnyDocumentEvent;

    public void afterBlogUpdate(
            @Observes @Updated @Blog Document d) {
        System.out.println("TestEventObserver:afterBlogUpdate");
        documentAfterBlogUpdate++;
    }


    public void afterDocumentUpdate(
            @Observes @Updated  Document d) {
        System.out.println("TestEventObserver:afterDocumentUpdate");
        documentAfterDocumentUpdate++;
    }
    
    public void onAnyBlogEvent(
            @Observes @Blog Document d) {
        System.out.println("TestEventObserver:onAnyBlogEvent");
        documentOnAnyBlogEvent++;
    }
    
    public void onAnyDocumentEvent(@Observes Document d){
        System.out.println("TestEventObserver:onAnyDocumentEvent");
        documentOnAnyDocumentEvent++;
        
    }
    
}
