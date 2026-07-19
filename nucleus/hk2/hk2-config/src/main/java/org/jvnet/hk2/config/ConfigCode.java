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


package org.jvnet.hk2.config;

import org.jvnet.hk2.config.TransactionFailure;

import java.beans.PropertyVetoException;

/**
 * Allows multiple object as part of the transaction but requires manual casting.
 *
 * @see SingleConfigCode Single Oject equivalent
 *
 * @author Jerome Dochez
 */
public interface ConfigCode {

	/**
	 * Runs the following command passing the configration object. The code will be run
	 * within a transaction, returning true will commit the transaction, false will abort
	 * it.
	 *
	 * @param params is the list of configuration objects protected by the transaction
     * @return true if the changes on param should be commited or false for abort.
     * @throws PropertyVetoException if the changes cannot be applied
     * to the configuration
	 */
    public Object run(ConfigBeanProxy... params) throws PropertyVetoException, TransactionFailure;
}
