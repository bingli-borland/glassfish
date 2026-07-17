/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package org.jvnet.libpam.impl;

/**
 *
 * @author R. Tyler Croy
 */
public interface FreeBSDCLibrary extends CLibrary {

  FreeBSDPasswd getpwnam(String username);

}
