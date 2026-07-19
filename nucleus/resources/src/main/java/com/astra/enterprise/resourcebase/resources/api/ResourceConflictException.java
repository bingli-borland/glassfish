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
 * This exception is thrown when a resource conflict is detected in sun-resources.xml
 */
public class ResourceConflictException extends Exception{

    /*Constructs a new ResourceConflictException with null as its detail message.*/
    public ResourceConflictException() {
    }

    /*Constructs a new exception with the specified detail message. */
    public ResourceConflictException(String msg) {
        super(msg);
    }

    /* Constructs a new exception with the specified cause.*/
    public ResourceConflictException(Throwable t) {
        super(t);
    }

    /*Constructs a new exception with the specified detail message and cause.*/
    public ResourceConflictException(String msg, Throwable t) {
        super(msg, t);
    }
}
