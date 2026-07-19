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
import java.security.cert.CertStore;
import javax.security.auth.callback.Callback;

/**
 * Callback for CertStore.
 *
 * <p> A CertStore is a generic repository for certificates.
 * CertStores may be searched to locate public key certificates,
 * as well as to put together certificate chains.
 * Such a search may be necessary when the caller needs to
 * verify a signature.
 *
 * @version %I%, %G%
 */
public class CertStoreCallback extends
        javax.security.auth.message.callback.CertStoreCallback {

    /**
     * Set the CertStore.
     *
     * @param certStore the certificate store, which may be null
     *		If null, the requester is assumed to already have
     *		access to the relevant certificate and/or chain.
     */
    public void setStore(CertStore certStore) {
	setCertStore(certStore);
    }
}
