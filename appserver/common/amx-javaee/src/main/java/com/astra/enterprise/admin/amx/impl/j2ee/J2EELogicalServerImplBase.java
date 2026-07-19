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

import com.astra.enterprise.admin.amx.j2ee.J2EELogicalServer;

import javax.management.AttributeNotFoundException;
import javax.management.ObjectName;
import java.io.Serializable;
import java.util.Map;

/**
Base interface only (for cluster and standalone server)
 */
public class J2EELogicalServerImplBase
        extends J2EEManagedObjectImplBase {

    public J2EELogicalServerImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends J2EELogicalServer> intf) {
        super(parentObjectName, meta, intf);
    }

    public int getstate() {
        throw new RuntimeException(new AttributeNotFoundException("state"));
    }

    public void start() {
        throw new RuntimeException("can't start");
    }

    public void startRecursive() {
        throw new RuntimeException("can't startRecursive");
    }

    public void stop() {
        throw new RuntimeException("can't stop");
    }

    /**
     * starts the app
     */
    public void startApp(String appID, Map<String, Serializable> optional) {
        /*
        final OldApplicationsConfigMBean oldApplicationsMBean =
        getOldConfigProxies().getOldApplicationsConfigMBean();

        final Map<String,Serializable> m = TypeCast.asMap(
        oldApplicationsMBean.startAndReturnStatusAsMap( appID, getSelfName(), optional ) );
        checkDeploymentStatusForExceptions( m );
         */
    }

    /**
     * stops the app
     */
    public void stopApp(String appID, Map<String, Serializable> optional) {
        /*
        final OldApplicationsConfigMBean oldApplicationsMBean =
        getOldConfigProxies().getOldApplicationsConfigMBean();

        final Map<String,Serializable>    m = TypeCast.asMap(
        oldApplicationsMBean.stopAndReturnStatusAsMap( appID, getSelfName(), optional ) );

        checkDeploymentStatusForExceptions( m );
         */
    }
    /**
     * Checks the DeploymentStatus and all substages.
     *
     * Can't depend on SUCCESS or FAILURE as the backend.DeploymentStatus sets
     * the stageStatus to its own codes. Cannot import backend.DeploymentStatus
     * to translate the codes.
    private void
    checkDeploymentStatusForExceptions( Map<String,Serializable > m )
    {
    DeploymentStatus status = DeploymentSupport.mapToDeploymentStatus( m );

    Throwable t = status.getStageThrowable();

    final Iterator<DeploymentStatus> it = status.getSubStagesList().iterator();
    while ( ( t == null ) && ( it.hasNext() ) )
    {
    final DeploymentStatus m1 = it.next();
    t = status.getThrowable();
    }
    if ( null != t )
    {
    throw new RuntimeException( status.getStageStatusMessage() );
    }
    }
     */
}

