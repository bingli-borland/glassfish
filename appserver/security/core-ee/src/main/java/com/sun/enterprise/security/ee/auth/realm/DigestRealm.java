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


package com.sun.enterprise.security.ee.auth.realm;

import com.sun.enterprise.security.auth.digest.api.DigestAlgorithmParameter;


/**
 *
 * @author K.Venugopal@sun.com
 */
public interface DigestRealm {
    public boolean validate(String username,DigestAlgorithmParameter params[]);
}
