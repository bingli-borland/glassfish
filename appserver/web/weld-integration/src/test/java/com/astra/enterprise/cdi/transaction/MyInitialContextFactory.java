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


package com.astra.enterprise.cdi.transaction;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.naming.spi.InitialContextFactory;
import java.util.Hashtable;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class MyInitialContextFactory implements InitialContextFactory {
    private static InitialContext initialContext;

    @Override
    public Context getInitialContext(Hashtable<?, ?> environment) throws NamingException {
        return initialContext;
    }

    public static void setInitialContext( InitialContext initialContext1 ) {
        initialContext = initialContext1;
    }
}
