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


/*
 * JndiMBean.java
 *
 * Created on March 8, 2004, 1:42 PM
 */

package com.sun.enterprise.admin.monitor.jndi;

import javax.management.DynamicMBean;
import javax.management.MBeanException;
import javax.naming.NameClassPair;
import javax.naming.NamingException;

/**
 * The JndiMBean DynamicMBean interface.
 * @author Rob Ruyak
 */
public interface JndiMBean extends DynamicMBean {

    /**
     * Gets the jndi naming entries given a particular context
     * or subcontext.
     *
     * @param context The context name under which the entries live.
     * @return An array of serializable NameClassPair objects.
     * @throws MBeanException when an error occurs in retrieving the entries.
     */
    public java.util.ArrayList getNames(String context) throws NamingException;

}
