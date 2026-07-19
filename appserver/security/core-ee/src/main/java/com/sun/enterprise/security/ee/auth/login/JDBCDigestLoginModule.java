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


package com.sun.enterprise.security.ee.auth.login;


import com.sun.enterprise.security.auth.realm.InvalidOperationException;
import com.sun.enterprise.security.auth.realm.NoSuchUserException;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author K.Venugopal@sun.com
 */
public class JDBCDigestLoginModule extends DigestLoginModule {

    public JDBCDigestLoginModule() {
    }

    protected Enumeration getGroups(String username) {
        try {
            return this.getRealm().getGroupNames(username);
        } catch (InvalidOperationException ex) {
            Logger.getLogger("global").log(Level.SEVERE, null, ex);
        } catch (NoSuchUserException ex) {
            Logger.getLogger("global").log(Level.SEVERE, null, ex);
        } 
        return null;
    }
}
