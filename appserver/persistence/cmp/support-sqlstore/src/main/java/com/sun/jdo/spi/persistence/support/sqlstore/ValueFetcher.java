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
 * ValueFetcher.java
 *
 * Created on March 15, 2002
 * @author  Daniel Tonn
 */
package com.sun.jdo.spi.persistence.support.sqlstore;

/**
 * Interface wrapping values that can be fetched by index.
 */
public interface ValueFetcher 
{
    /**
     * Returns a specific value from this ValueFetcher.
     * @param whichOne indicates which value to be returned 
     */
    public Object getValue(int whichOne);

}
