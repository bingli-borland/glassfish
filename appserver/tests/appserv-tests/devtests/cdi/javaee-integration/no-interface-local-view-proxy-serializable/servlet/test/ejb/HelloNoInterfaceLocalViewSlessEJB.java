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
public class HelloNoInterfaceLocalViewSlessEJB {
    public void method1(String msg) {
        System.out.println("Hello" + msg);
    }
    

}
