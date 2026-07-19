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

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Server;

import com.astra.enterprise.admin.amx.core.Util;
import com.astra.enterprise.admin.amx.impl.util.Issues;
import com.astra.enterprise.admin.amx.impl.util.ObjectNameBuilder;
import com.astra.enterprise.admin.amx.impl.config.ConfigBeanRegistry;
import com.astra.enterprise.admin.amx.j2ee.J2EEDomain;
import com.astra.enterprise.admin.amx.j2ee.J2EEManagedObject;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.util.List;

/**
 * Base implementation for the J2EEDomain for DAS and non-DAS server instances.
 */
public class J2EEDomainImpl extends J2EEManagedObjectImplBase {

    public static final Class<? extends J2EEManagedObject> INTF = J2EEDomain.class;

    private String serverName = "server";

    public J2EEDomainImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
        Issues.getAMXIssues().notDone("J2EEDomainImpl needs to account for DAS/non-DAS");
    }

    /**
     * JSR 77 impl
     *
     * @return String representation of the ObjectName
     */
    public String[] getservers() {

        return getChildrenAsStrings(J2EETypes.J2EE_SERVER);
    }

    @Override
    protected String getExtraObjectNameProps(final MBeanServer server, final ObjectName nameIn) {
        // SPECIAL CASE per JSR 77 spec:
        // add the 'name' property even though this is a singleton
        String props = super.getExtraObjectNameProps(server, nameIn);
        final String nameProp = Util.makeNameProp(nameIn.getDomain());
        props = Util.concatenateProps(props, nameProp);

        return props;
    }

    @Override
    protected void
    registerChildren() {

        final ObjectNameBuilder builder = getObjectNames();

        final MetadataImpl meta = defaultChildMetadata();
        List<Server> servers = getDomain().getServers().getServer();
        for (Server server : servers) {

            meta.setCorrespondingConfig(ConfigBeanRegistry.getInstance().getObjectNameForProxy(server));
            final DASJ2EEServerImpl impl = new DASJ2EEServerImpl(getObjectName(), meta);
            ObjectName serverObjectName = builder.buildChildObjectName(J2EETypes.J2EE_SERVER, server.getName());
            registerChild(impl, serverObjectName);
        }
        //ImplUtil.getLogger().info( "Registered J2EEDomain as " + getObjectName() + " with J2EEServer of " + serverObjectName);
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }
}







