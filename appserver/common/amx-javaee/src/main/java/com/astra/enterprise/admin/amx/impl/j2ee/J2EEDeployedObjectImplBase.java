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

import com.astra.enterprise.admin.amx.j2ee.J2EEDeployedObject;

import javax.management.ObjectName;

/**
 */
public class J2EEDeployedObjectImplBase extends J2EEManagedObjectImplBase // implements J2EEDeployedObject
{
    public J2EEDeployedObjectImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends J2EEDeployedObject> intf) {
        super(parentObjectName, meta, intf);
    }

    public String getdeploymentDescriptor() {
        /*
         * FindBugs warns about the confusing mismatch between this method's
         * name and the name of the method it invokes.  This method - and
         * getserver below - are intended this way.
         */
        return metadata().getDeploymentDescriptor();
    }

    public String getserver() {
        return getServerObjectName().toString();
    }

    public void start() {
        checkstateManageable();
    //getDelegate().invoke( "start", null, null );
    }

    public void startRecursive() {
        start();
    }

    public void stop() {
        checkstateManageable();
    //getDelegate().invoke( "stop", null, null );
    }

    private void checkstateManageable() {
        if (!isstateManageable()) {
            throw new UnsupportedOperationException("stateManageable is false");
        }
    }
}




