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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.util.Iterator;

/**
 * This interface is to define the functionality of a query Parser.
 */
public interface QueryParser 
{
    /**
     * This method returns an iterator over the parameter types of the
     * specified parameter declaration. The types are represented by their name, thus
     * the Iterator's next method returns Strings.
     * @param parameterDeclarations parameter declaration string.
     * @returns an iterator over parameter types.
     */
    Iterator parameterTypeIterator(String parameterDeclarations);
}
