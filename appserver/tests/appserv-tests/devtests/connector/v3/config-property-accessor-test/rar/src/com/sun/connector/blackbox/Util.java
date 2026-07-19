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


package com.sun.connector.blackbox;

import javax.resource.ResourceException;
import javax.resource.spi.ConnectionRequestInfo;
import javax.resource.spi.ManagedConnectionFactory;
import javax.resource.spi.SecurityException;
import javax.resource.spi.security.PasswordCredential;
import javax.security.auth.Subject;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.Set;

public class Util {
    static public PasswordCredential getPasswordCredential
            (final ManagedConnectionFactory mcf,
             final Subject subject, ConnectionRequestInfo info)
            throws ResourceException {

        if (subject == null) {
            if (info == null) {
                return null;
            } else {
                JdbcConnectionRequestInfo myinfo =
                        (JdbcConnectionRequestInfo) info;
                PasswordCredential pc =
                        new PasswordCredential(myinfo.getUser(),
                                myinfo.getPassword().toCharArray());
                pc.setManagedConnectionFactory(mcf);
                return pc;
            }
        } else {
            PasswordCredential pc =
                    (PasswordCredential) AccessController.doPrivileged
                            (new PrivilegedAction() {
                                public Object run() {
                                    Set creds = subject.getPrivateCredentials
                                            (PasswordCredential.class);
                                    Iterator iter = creds.iterator();
                                    while (iter.hasNext()) {
                                        PasswordCredential temp =
                                                (PasswordCredential) iter.next();
                                        if (temp.getManagedConnectionFactory().
                                                equals(mcf)) {
                                            return temp;
                                        }
                                    }
                                    return null;
                                }
                            });
            if (pc == null) {
                throw new SecurityException("No PasswordCredential found");
            } else {
                return pc;
            }
        }
    }

    static public boolean isEqual(String a, String b) {
        if (a == null) {
            return (b == null);
        } else {
            return a.equals(b);
        }
    }

    static public boolean isPasswordCredentialEqual(PasswordCredential a,
                                                    PasswordCredential b) {
        if (a == b) return true;
        if ((a == null) && (b != null)) return false;
        if ((a != null) && (b == null)) return false;
        if (!isEqual(a.getUserName(), b.getUserName())) return false;
        String p1 = null;
        String p2 = null;
        if (a.getPassword() != null) {
            p1 = new String(a.getPassword());
        }
        if (b.getPassword() != null) {
            p2 = new String(b.getPassword());
        }
        return (isEqual(p1, p2));
    }

}
