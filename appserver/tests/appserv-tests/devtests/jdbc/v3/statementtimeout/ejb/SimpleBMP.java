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


package com.sun.s1asdev.jdbc.statementtimeout.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleBMP
        extends EJBLocalObject {
    public boolean statementTest();

    public boolean preparedStatementTest();

    public boolean callableStatementTest();
}
