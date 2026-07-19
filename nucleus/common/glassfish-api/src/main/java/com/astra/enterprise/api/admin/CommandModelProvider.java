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


package com.astra.enterprise.api.admin;

/**
 *
 * Interface denoting administrative commands that provide their
 * model.
 *
 * @author Jerome Dochez
 */
public interface CommandModelProvider {

    CommandModel getModel();
}
