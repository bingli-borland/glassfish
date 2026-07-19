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


package com.sun.jndi.ldap.ctl;

import java.io.IOException;
import com.sun.jndi.ldap.BasicControl;

/**
 * This class implements the LDAPv3 Request Control for Tree Delete as
 * defined in <tt>draft-armijo-ldap-treedelete-02.txt</tt>
 *
 * The control has no control value.
 *
 * @author Vincent Ryan
 */
final public class TreeDeleteControl extends BasicControl {

    /**
     * The tree delete control's assigned object identifier
     * is 1.2.840.113556.1.4.805.
     */
    public static final String OID = "1.2.840.113556.1.4.805";

    private static final long serialVersionUID = 1278332007778853814L;

    /**
     * Constructs a tree delete critical control.
     */
    public TreeDeleteControl() {
	super(OID, true, null);
    }

    /**
     * Constructs a tree delete control.
     *
     * @param	criticality The control's criticality setting.
     */
    public TreeDeleteControl(boolean criticality) {
	super(OID, criticality, null);
    }
}
