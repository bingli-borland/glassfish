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


package com.sun.s1asdev.ejb.ejb30.clientview.exceptions;

import javax.ejb.FinderException;

// Remote business interface

public interface Hello
{

    void runTxRolledbackTest();
    void runTxRequiredTest();
    void runNoSuchObjectTest();

    void runAppExceptionTest();
    void runRollbackAppExceptionTest();
    void runAccessDeniedExceptionTest();

}
