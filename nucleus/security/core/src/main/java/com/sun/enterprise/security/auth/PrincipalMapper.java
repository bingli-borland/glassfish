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


package com.sun.enterprise.security.auth;

import java.security.Principal;
import java.util.Properties;

/**
 *
 *  Enables formatting of principal retrieved from message eg: P-Asserted-Identity  values.
 * eg: "Cullen Jennings" <sip:fluffy@cisco.com> value can be mapped/formatted to
 *      "CullenJ".
 * @author k.venugopal@sun.com
 */

public interface PrincipalMapper {

    public void initialize(Properties props);
    /**
     *
     * converts values in to a format understood by the container/container backend eg: database, ldap etc.
     *
     * @param assrtId P-Asserted-Identity values.
     * @return P-Asserted-Identity values in a format understood by the container.
     */
    public Principal[] mapIdentity(Principal[] assrtId);
}
