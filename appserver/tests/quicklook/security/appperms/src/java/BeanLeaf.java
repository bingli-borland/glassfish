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


package myapp;


import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;

@Singleton
public class BeanLeaf {

    @EJB
    private BeanMessageInterface msg;

    String MESSAGE_POST = "PostBeanLeaf";
    String MESSAGE_HELLO = "HelloBeanLeaf";
    
    @PostConstruct
    public void afterConstruct() {
        if (msg != null && !msg.getMessage().contains(MESSAGE_POST)){
	  msg.appendMessage(MESSAGE_POST);
	}
    }

    public String sayHello() {
        if (msg != null && !msg.getMessage().contains(MESSAGE_HELLO)){
	  msg.appendMessage(MESSAGE_HELLO);
	}
        return "Hello from: " + this.getClass().getName() + "; " + System.identityHashCode(this);
    }
    
}
