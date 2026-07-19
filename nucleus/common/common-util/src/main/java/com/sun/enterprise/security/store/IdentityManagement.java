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


package com.sun.enterprise.security.store;

import org.jvnet.hk2.annotations.Contract;

/** A @link {Contract} that satisfies credential information requirements of server.
 * All the sub-systems should look up a service that
 * implements this contract. The name of the service implies the functionality.
 *
 * @author &#2325;&#2375;&#2342;&#2366;&#2352 (km@dev.java.net)
 */
@Contract
public interface IdentityManagement {

    /** Returns the master password as a character array. The master password is what unlocks the secure store
     *  where primary keys (and trusted certificates) are stored.
     *
     * @return a character array that represents the master password.
     */
    char[] getMasterPassword();

    //more passwords could be added.
}
