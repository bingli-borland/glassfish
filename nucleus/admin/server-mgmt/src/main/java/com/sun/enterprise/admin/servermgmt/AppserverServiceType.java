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


package com.sun.enterprise.admin.servermgmt;

/** A type that defines the application server entity that can have service
 *  support. Currently, only a <code> Domain </code> and <code> Noade Agent </code>
 *  can have such support.
 *  @since 9.1
 *  @author Kedar Mhaswade
 *
 */
    public enum AppserverServiceType {
        Domain,
        NodeAgent
    }
