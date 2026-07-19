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


package com.astra.enterprise.admin.amx.core;

import com.astra.enterprise.admin.amx.core.proxy.ProxyFactory;
import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;

import javax.management.MBeanServerConnection;


/**
	@deprecated Extra information available about each {@link AMXProxy}.  Most
	of these fields are for advanced use and/or direct use of JMX.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
@Deprecated
public interface Extra extends StdAttributesAccess, MetaGetters, AMXProxy
{
	/**
		Get the MBeanServerConnection.
	 */
	public MBeanServerConnection		mbeanServerConnection();
    
	/**
		@return the {@link ProxyFactory} that created this proxy.
	 */
	public ProxyFactory		proxyFactory();
    
    /** return a compilable Java interface representing this MBean */
    public String java();
}








