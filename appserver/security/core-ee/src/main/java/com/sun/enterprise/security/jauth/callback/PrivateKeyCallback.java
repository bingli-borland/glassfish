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

import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import javax.security.auth.callback.Callback;
import javax.security.auth.x500.X500Principal;

/**
 * Callback for private key and corresponding certificate chain.
 *
 * @version %I%, %G%
 */
public class PrivateKeyCallback 
        extends javax.security.auth.message.callback.PrivateKeyCallback {

    /**
     * Marker interface for private key request types.
     */
    public static interface Request extends
            javax.security.auth.message.callback.PrivateKeyCallback.Request { };

    /**
     * Request type for private keys that are identified via an alias.
     */
    public static class AliasRequest extends
            javax.security.auth.message.callback.PrivateKeyCallback.AliasRequest
            implements Request {

        /**
         * Construct an AliasRequest with an alias.
         *
         * <p> The alias is used to directly identify the private key
         * to be returned.  The corresponding certificate chain for the
         * private key is also returned.
         *
         * <p> If the alias is null,
         * the handler of the callback relies on its own default.
         *
         * @param alias name identifier for the private key, or null.
         */
        public AliasRequest(String alias) {
            super(alias);
        }
    }

    /**
     * Request type for private keys that are identified via a SubjectKeyID
     */
    public static class SubjectKeyIDRequest extends
            javax.security.auth.message.callback.PrivateKeyCallback.SubjectKeyIDRequest
            implements Request {

        /**
         * Construct a SubjectKeyIDRequest with an subjectKeyID.
         *
         * <p> The subjectKeyID is used to directly identify the private key
         * to be returned.  The corresponding certificate chain for the
         * private key is also returned.
         *
         * <p> If the subjectKeyID is null,
         * the handler of the callback relies on its own default.
         *
         * @param subjectKeyID identifier for the private key, or null.
         */
        public SubjectKeyIDRequest(byte[] subjectKeyID) {
            super(subjectKeyID);
        }
    }

    /**
     * Request type for private keys that are identified via an
     * issuer/serial number.
     */
    public static class IssuerSerialNumRequest extends
           javax.security.auth.message.callback.PrivateKeyCallback.IssuerSerialNumRequest
           implements Request {

        /**
         * Constructs a IssuerSerialNumRequest with an issuer/serial number.
         *
         * <p> The issuer/serial number are used to identify a
         * public key certificate.  The corresponding private key
         * is returned in the callback.  The corresponding certificate chain
         * for the private key is also returned.
         *
         * If the issuer/serialNumber parameters are null,
         * the handler of the callback relies on its own defaults.
         *
         * @param issuer the X500Principal name of the certificate issuer,
         *                or null.
         *
         * @param serialNumber the serial number of the certificate,
         *                or null.
         */
        public IssuerSerialNumRequest(X500Principal issuer,
                                        BigInteger serialNumber) {
            super(issuer, serialNumber);
        }
    }

    /**
     * Constructs this PrivateKeyCallback with a private key Request object.
     *
     * <p> The <i>request</i> object identifies the private key
     * to be returned.  The corresponding certificate chain for the
     * private key is also returned.
     *
     * <p> If the <i>request</i> object is null,
     * the handler of the callback relies on its own default.
     *
     * @param request identifier for the private key, or null.
     */
    public PrivateKeyCallback(Request request) {
        super(request);
    }

    /**
     * Get the Request object which identifies the private key to be returned.
     *
     * @return the Request object which identifies the private key
     *		to be returned, or null.  If null, the handler of the callback
     *		relies on its own default.
     */
    public Request getRequest() {
	return (Request)super.getRequest();
    }
}
