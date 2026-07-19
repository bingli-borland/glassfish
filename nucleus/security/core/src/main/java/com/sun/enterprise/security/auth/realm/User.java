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


package com.sun.enterprise.security.auth.realm;

import java.security.Principal;

import java.util.Enumeration;


/**
 * All users are principals ... perhaps in the native OS, perhaps
 * not.
 *
 * <P> Users always have authentication information, which is used
 * to validate a user's proferred credentials.  Different kinds of
 * realms use different kinds of authentication information.  For
 * example, realms could use X.509 public key certificates, shared
 * passphrases, encrypted passwords, smart cards, or biometric data
 * to figure out if the user's credentials are valid.
 * 
 * <P> Users typically have attributes that identify privileges 
 * granted/possesed by the user.
 *
 * @author Harish Prabandham
 */

public interface User extends Principal {
    /**
     * Returns the realm with which this user is associated.
     */
    Realm getRealm () throws NoSuchRealmException;


    /**
     * Returns the single requested attribute for the user.
     *
     * @param name string identifying the attribute.
     * @return value of that attribute, or null if no value
     *	has been defined
     */
    Object getAttribute (String name);


    /**
     * Returns an enumeration of the keys for the attributes
     * supported for this user.
     */
    Enumeration	getAttributeNames ();
}
