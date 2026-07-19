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


package com.astra.enterprise.resources.javamail;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

/**
 *
 * @author peterw99
 */
public class MailSessionAuthenticator extends Authenticator {

    private final Properties props;

    public MailSessionAuthenticator(Properties props) {
        this.props = props;
    }

    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        PasswordAuthentication authenticator = null;
        String protocol = getRequestingProtocol();
        if(protocol != null) {
            String password = props.getProperty("mail." + protocol + ".password");
            String username = getDefaultUserName();
            if(password != null && username != null) {
                authenticator = new PasswordAuthentication(username, password);
            }
        }
        return authenticator;
    }

}
