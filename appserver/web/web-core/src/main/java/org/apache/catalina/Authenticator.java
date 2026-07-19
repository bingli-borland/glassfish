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


package org.apache.catalina;


import org.apache.catalina.HttpRequest;

import javax.servlet.ServletException;

/**
 * An <b>Authenticator</b> is a component (usually a Valve or Container) that
 * provides some sort of authentication service.  The interface itself has no
 * functional significance,  but is used as a tagging mechanism so that other
 * components can detect the presence (via an "instanceof Authenticator" test)
 * of an already configured authentication service.
 *
 * @author Craig R. McClanahan
 * @version $Revision: 1.2 $ $Date: 2005/12/08 01:27:13 $
 */

public interface Authenticator {
    public void login(String userName, char[] password, HttpRequest request)
            throws ServletException;

    public void logout(HttpRequest request) throws ServletException;
}
