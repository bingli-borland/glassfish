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


package soapfault.ejb;

public class SimpleSoapException extends Exception {
    
    private String reason;
    
    public SimpleSoapException(String reason) {
        this.reason = reason;
    }
    
    public String getReason() {
        return reason;
    }
}
