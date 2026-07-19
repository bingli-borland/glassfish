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


package org.jvnet.libpam.impl;

/**
 *
 * @author Sebastian Sdorra
 */
public interface SolarisCLibrary extends CLibrary {

  SolarisPasswd getpwnam(String username);

}
