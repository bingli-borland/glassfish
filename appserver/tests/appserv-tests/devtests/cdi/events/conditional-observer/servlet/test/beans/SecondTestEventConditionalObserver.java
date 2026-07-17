/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package test.beans;

import java.io.Serializable;

import javax.enterprise.context.ConversationScoped;
import javax.enterprise.event.Observes;
import javax.enterprise.event.Reception;

@ConversationScoped
public class SecondTestEventConditionalObserver implements Serializable{
    public static int documentCreatedEvent = 0;

    //should not get called as there is no conversation is in this test
    public void onDocumentCreate(@Observes(notifyObserver=Reception.IF_EXISTS) 
            @Created Document d) {
        System.out.println("TestEventObserver:onDocumentCreate");
        documentCreatedEvent++;
    }

}
