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


package test;

import javax.ejb.EJB;

import test.ejb.stateful.SFHello;

public class Client {
    private static @EJB SFHello sful1; 
    private static @EJB(name="ejb/sfhello") SFHello sful2; 

    public void main(String[] args) {
    }
}
