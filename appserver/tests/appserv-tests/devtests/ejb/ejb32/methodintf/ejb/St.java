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


package ejb32.methodintf;

@javax.ejb.Remote
public interface St {

    public void test() throws Exception;
    public boolean verify() throws Exception;
}
