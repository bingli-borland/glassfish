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
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

@Singleton
public class BeanMessage implements BeanMessageInterface{

    private String message = "";

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
        System.out.println("BeanMessage: setMessage="+this.message);
    }

    public void appendMessage(String message) {
        this.message += message;
        System.out.println("BeanMessage: appendMessage="+this.message);
    }
    
    public String sayHello() {
        return "Hello from: " + this.getClass().getName() + "; " + System.identityHashCode(this);
    }
    
}
