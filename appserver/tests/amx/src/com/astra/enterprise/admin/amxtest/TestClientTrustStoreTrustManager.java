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


package com.astra.enterprise.admin.amxtest;

import com.sun.appserv.management.client.TrustStoreTrustManager;

import java.io.File;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;


public final class TestClientTrustStoreTrustManager
        extends TrustStoreTrustManager {
    public TestClientTrustStoreTrustManager() {
        this(new File("./TestClient-TrustStore"), "changeme".toCharArray());
    }

    public TestClientTrustStoreTrustManager(
            final File trustStore,
            final char[] password) {
        super(trustStore, password);
    }

    protected boolean
    shouldAddToTrustStore(final Certificate c) {
        // we are testing; don't bother the user
        return (true);
    }

    protected void
    addCertificateToTrustStore(
            final String alias,
            final Certificate c)
            throws IOException,
            KeyStoreException, NoSuchAlgorithmException, CertificateException {
        super.addCertificateToTrustStore(alias, c);
        System.out.println("added certificate to truststore: " + c);
    }
}
