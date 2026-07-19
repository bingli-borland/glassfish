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

import java.security.KeyStore;
import javax.security.auth.callback.Callback;

/**
 * Callback for trusted certificate KeyStore.
 *
 * <p> A trusted certificate KeyStore may be used to determine
 * whether a given certificate chain can be trusted.
 *
 * @version %I%, %G%
 */
public class TrustStoreCallback
        extends javax.security.auth.message.callback.TrustStoreCallback {

    /**
     * Set the trusted certificate KeyStore.
     *
     * @param trustStore the trusted certificate KeyStore,
     *		which must already be loaded.
     */
    public void setStore(KeyStore trustStore) {
	setTrustStore(trustStore);
    }
}
