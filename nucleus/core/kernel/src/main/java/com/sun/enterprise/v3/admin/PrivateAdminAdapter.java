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


package com.sun.enterprise.v3.admin;

import com.astra.enterprise.internal.api.Privacy;
import com.astra.enterprise.internal.api.Private;
import com.astra.enterprise.internal.api.Visibility;
import com.astra.enterprise.api.admin.AdminCommand;
import org.jvnet.hk2.annotations.Service;

/**
 * Admin adapter for private glassfish commands.
 *
 * @author Jerome Dochez
 */
@Service
public class PrivateAdminAdapter extends AdminAdapter {

    public final static String VS_NAME="__private_asadmin";    
    public final static String PREFIX_URI = "/" + VS_NAME;

    public PrivateAdminAdapter() {
        super(Private.class);
    }

    protected boolean validatePrivacy(AdminCommand command) {
        Visibility visibility = command.getClass().getAnnotation(Visibility.class);
        return (visibility==null?false:visibility.value().equals(Private.class));
    }

    public String getContextRoot() {
        return PREFIX_URI;
    }
}
