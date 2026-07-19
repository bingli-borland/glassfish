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


package com.sun.enterprise.security.jauth.callback;

import javax.security.auth.Subject;
import javax.security.auth.kerberos.*;
import javax.security.auth.callback.Callback;

/**
 * Callback for Kerberos Key.
 *
 * @version 1.4, 03/03/04
 */
public class KerberosKeyCallback implements Callback {

    private KerberosPrincipal owner;
    private KerberosKey key;

    /**
     * Constructs this KerberosSubjectCallback with a KerberosPrincipal.
     *
     * <p> The <i>owner</i> input parameter
     * specifies the owner of the KerberosKey to be returned.
     *
     * @param owner the owner of the KerberosKey to be returned
     */
    public KerberosKeyCallback(KerberosPrincipal owner) {
	this.owner = owner;
    }

    /**
     * Get the owner.
     *
     * @return the owner
     */
    public KerberosPrincipal getOwner() {
	return owner;
    }

    /**
     * Set the requested Kerberos key.
     *
     * @param key the Kerberos key
     */
    public void setKey(KerberosKey key) {
	this.key = key;
    }

    /**
     * Get the requested Kerberos key.
     *
     * @return the Kerberos key
     */
    public KerberosKey getKey() {
	return key;
    }
}
