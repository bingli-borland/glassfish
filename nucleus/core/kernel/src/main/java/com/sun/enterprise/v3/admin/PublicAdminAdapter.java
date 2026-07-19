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

import com.astra.enterprise.internal.api.Visibility;
import com.astra.enterprise.internal.api.Public;
import com.astra.enterprise.api.admin.AdminCommand;
import org.jvnet.hk2.annotations.Service;

/**
 * Adapter for public administrative commands.
 *
 * @author Jerome Dochez
 */
@Service
public class PublicAdminAdapter extends AdminAdapter {

    public final static String VS_NAME="__asadmin";    
    public final static String PREFIX_URI = "/" + VS_NAME;

    public PublicAdminAdapter() {
        super(Public.class);
    }

    public String getContextRoot() {
        return PREFIX_URI;
    }

    protected boolean validatePrivacy(AdminCommand command) {
        Visibility visibility =  command.getClass().getAnnotation(Visibility.class);
        return (visibility==null?true:visibility.value().equals(Public.class));
    }
}
