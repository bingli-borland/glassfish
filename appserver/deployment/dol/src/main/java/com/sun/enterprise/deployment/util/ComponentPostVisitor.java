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


package com.sun.enterprise.deployment.util;

import org.jvnet.hk2.annotations.Contract;
import com.astra.enterprise.api.deployment.archive.ReadableArchive;

/**
 * This class does the necessary post processing for J2EE Component DOL  
 * related classes 
 *
 */
@Contract
public interface ComponentPostVisitor extends ComponentVisitor {
    public void setArchive(ReadableArchive archive);
}
