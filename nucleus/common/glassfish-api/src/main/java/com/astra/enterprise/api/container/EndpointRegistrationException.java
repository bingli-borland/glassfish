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


package com.astra.enterprise.api.container;

/**
 * Exception, which will be thrown on endpoint registration problems.
 * 
 * @author Alexey Stashok
 */
public class EndpointRegistrationException extends Exception {
    public EndpointRegistrationException() {
    }

    public EndpointRegistrationException(String message) {
        super(message);
    }
}
