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


package com.sun.s1asdev.ejb.ejb30.clientview.exceptions;

// Remote business interface
import javax.ejb.Remote;

@Remote
public interface SlessRemoteBusiness 
{

    void forceTransactionRequiredException();

    void forceTransactionRolledbackException();

    void throwRuntimeAppException() throws RuntimeAppException;

    void throwRollbackAppException() throws RollbackAppException;
    
    void denied();
}
