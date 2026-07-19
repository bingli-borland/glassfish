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


/*
 * PortValidator.java
 *
 * Created on August 11, 2003, 7:44 PM
 */

package com.sun.enterprise.admin.servermgmt;

import com.sun.enterprise.util.i18n.StringManager;

import com.sun.enterprise.util.net.NetUtils;

/**
 * This validator ensures that the specified port is not in use.
 * @author  kebbs
 */
public class PortValidator extends Validator {

    private static final StringManager _strMgr = 
        StringManager.getManager(PortValidator.class);

    /** Creates a new instance of PortValidator */
    public PortValidator(String name) {
        super(name, java.lang.Integer.class);
    }
 
     /**
     * Validates the given Port.
     * @param str Must be the absolute path of the File that will be validated.
     * @throws InvalidConfigException
     */
    public void validate(Object obj) throws InvalidConfigException
    {
        super.validate(obj);
        if (!NetUtils.isPortFree(((Integer)obj).intValue())) {
            throw new InvalidConfigException(
                _strMgr.getString("portValidator.in_use", obj));
        }
    }
}
