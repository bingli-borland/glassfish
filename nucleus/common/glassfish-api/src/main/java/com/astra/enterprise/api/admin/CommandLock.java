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

import java.lang.annotation.*;

/**
 * Annotation used to indicate what type of lock to acquire before
 * executing an admin command.  By default (witout this annotation),
 * admin commands acquire a shared lock, allowing multiple admin commands
 * to execute in parallel.  Some commands, such as the synchronization
 * command and the quiesce command require the exclusive lock to prevent
 * any other admin commands from executing.  Admin commands that are
 * "read-only" and don't change any configuration state don't need any
 * lock.
 *
 * @author Bill Shannon
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface CommandLock {

    /**
     * The type of command lock.
     */
    public enum LockType { NONE, SHARED, EXCLUSIVE };

    /**
     * Returns the type of lock to acquire.
     *
     * @return the lock type
     */
    LockType value();
}
