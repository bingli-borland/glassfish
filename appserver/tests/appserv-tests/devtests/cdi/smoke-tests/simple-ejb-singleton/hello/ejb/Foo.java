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


package com.acme;

import javax.ejb.*;

public class Foo {

    @EJB Hello hello;
    @javax.inject.Inject TestBean tb;
    
    public boolean testInjection(){
        return tb != null;
    }

}
