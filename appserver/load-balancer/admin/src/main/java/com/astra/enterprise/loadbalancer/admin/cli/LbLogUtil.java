/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.loadbalancer.admin.cli;

import com.sun.enterprise.util.i18n.StringManager;
import com.sun.logging.LogDomains;
import java.util.logging.Logger;

/**
 *
 * @author Kshitiz Saxena
 */
public class LbLogUtil {

    private static final StringManager _strMgr =
            StringManager.getManager(LbLogUtil.class);

    private static final Logger _logger = LogDomains.getLogger(LbLogUtil.class, LogDomains.ADMIN_LOGGER);

    public static StringManager getStringManager(){
        return _strMgr;
    }

    public static Logger getLogger(){
        return _logger;
    }
}
