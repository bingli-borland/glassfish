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

import java.util.Map;
import javax.management.ObjectName;

/**
 * Used to store extra data in MBeans without having to impact differing constructors.
 * @author llc
 */
public interface Metadata {
    public <T> T getMetadata(final String name, final Class<T> clazz);

    public void add( final String key, final Object value);

    public ObjectName getCorrespondingConfig();
    public ObjectName getCorrespondingRef();
    public String getDeploymentDescriptor();

    public Map<String,Object> getAll();

    /** ObjectName of corresponding Config MBean, if any */
    public static final String CORRESPONDING_CONFIG = "Config";

    /** ObjectName of corresponding Config reference MBean, if any */
    public static final String CORRESPONDING_REF = "CorrespondingRef";

    /** Object reference to parent mbean (the object, not the ObjectName) */
    public static final String PARENT = "Parent";

    /** Object reference to parent mbean (the object, not the ObjectName) */
    public static final String DEPLOYMENT_DESCRIPTOR = "DeploymentDescriptor";

}
