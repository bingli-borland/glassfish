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


package test.ejb;

import javax.ejb.Stateful;

@Stateful
public class HelloNoInterfaceLocalViewSfulEJB {
    
    private String message;
    public void setState(String msg){
        this.message = msg;
        
    }
    public String getState() {
        return this.message;
    }

}
