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


package com.astra.enterprise.admin.amx.impl.j2ee;

import java.util.Set;
import com.astra.enterprise.admin.amx.j2ee.EJBModule;
import static com.astra.enterprise.admin.amx.j2ee.J2EETypes.*;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.util.SetUtil;

public final class EJBModuleImpl extends J2EEModuleImplBase {
    public static final Class<EJBModule> INTF = EJBModule.class;

    public EJBModuleImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }

    private static final Set<String> EJB_TYPES	= SetUtil.newUnmodifiableStringSet(
        ENTITY_BEAN,
        STATELESS_SESSION_BEAN,
        STATEFUL_SESSION_BEAN,
        MESSAGE_DRIVEN_BEAN
    );

    public String[] getejbs() {
        return getChildrenAsStrings(EJB_TYPES);
    }
}
