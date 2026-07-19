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


package com.sun.s1asdev.ejb.ejb30.hello.session2full;

// Remote business interface

public interface Sless
{
    public String hello();

    public String hello2() throws javax.ejb.CreateException;

    public String getId();

    public Sless roundTrip(Sless s);

    public java.util.Collection roundTrip2(java.util.Collection collOfSless);
}
