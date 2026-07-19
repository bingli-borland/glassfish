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


package com.astra.enterprise.resourcebase.resources.api;

/**
 *
 * @author PRASHANTH ABBAGANI
 * 
 * Holds the status code/msg (including the exception) of the appropriate resource
 * create/delete functionality
 */
public class ResourceStatus {

    public final static int SUCCESS = 0;
    public final static int FAILURE = 1;
    public final static int WARNING = 2;

    int status = SUCCESS;
    String message;
    Throwable exception;
    boolean alreadyExists = false;
    
    public ResourceStatus(int status, String message) {
        this.status = status;
        this.message = message;
    }
    
    public ResourceStatus(int status, String message, boolean alreadyExists) {
        this.status = status;
        this.message = message;
        this.alreadyExists = alreadyExists;
    }
    
    public int getStatus() {
        return status;
    }
    
    public String getMessage() {
        return message;
    }
    
    public boolean isAlreadyExists() {
        return alreadyExists;
    }
    
    public Throwable getException(){
        return exception;
    }
    
    public void setException (Throwable t) {
        exception = t;
    }
}
