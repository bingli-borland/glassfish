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
 * PersistenceConfig.java
 *
 * Created on March 3, 2000
 *
 */
package com.sun.jdo.spi.persistence.support.sqlstore;

/**
 */
public interface PersistenceConfig
{
    Class getPersistenceCapableClass();

    Class getOidClass();

    java.lang.reflect.Field[] getKeyFields();

    String[] getKeyFieldNames();

    boolean hasVersionConsistency();

    boolean hasLocalNonDFGFields();

    java.lang.reflect.Constructor getConstructor();
}
