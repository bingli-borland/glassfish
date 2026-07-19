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


package beans;

import javax.ejb.CreateException;
import javax.ejb.EJBLocalHome;

public interface MessageCheckerHome extends EJBLocalHome {
    MessageChecker create() throws CreateException;

    boolean done() throws CreateException;

    int expectedResults() throws CreateException;

    void notifyAndWait() throws CreateException;
}
