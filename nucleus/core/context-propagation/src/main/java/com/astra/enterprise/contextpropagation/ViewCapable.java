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


package com.astra.enterprise.contextpropagation;

/**
 * Custom work contexts should implement this interface and store any data
 * to be propagated in the View instance that is provided to its factory.
 * Concrete instances are produced by the ContextViewFactory. They must
 * implement a public constructor that takes a single View argument. Instances 
 * must cache the view and use it to store artifacts to be propagated.
 */
public interface ViewCapable {
}
