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


package beans;

import javax.ejb.EJBLocalObject;


public interface MessageChecker extends EJBLocalObject {
    int getMessageCount();
    boolean done() ;
    int expectedResults();
    void notifyAndWait() ;
    boolean testAdminObjectResourceAdapterAssociation();
}
