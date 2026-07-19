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


package com.astra.enterprise.main.core.apiexporter;

import org.jvnet.hk2.annotations.Contract;

/**
 * This is a marker interface for the APIExporter bundle so the classloader
 * can be determined without using OSGi APIs.
 */
@Contract
public interface APIExporter {
}
