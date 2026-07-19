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


package com.sun.jdo.spi.persistence.support.sqlstore;

/**
 * This interface is used to unit test the StateManager.
 */
public interface TestStateManager
{
	/**
     * This method is used to test if a field identified by fieldName
     * is loaded in memory. It returns true is the field is loaded and
     * false, otehrwise.
	 */
	boolean testIsLoaded(String fieldName);

	/**
     * This method is used to test if a field identified by fieldNumber
     * is loaded in memory. It returns true is the field is loaded and
     * false otehrwise.
	 */
	boolean testIsLoaded(int fieldNumber);

	/**
     * This method is used to determine if an instance is in the autopersistent
	 * state. It returns true if the instance is autopersistence and false otherwise.
	 */
	boolean testIsAutoPersistent();
}

