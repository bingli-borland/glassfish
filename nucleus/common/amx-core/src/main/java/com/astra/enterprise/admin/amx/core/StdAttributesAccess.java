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

import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;

import javax.management.*;
import java.io.IOException;

/**
	@deprecated Direct access to JMX attributes and methods,
    These are "straight JMX" with no intervening processing whatsoever.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
@Deprecated
public interface StdAttributesAccess
{
    /** Direct access to the MBeanServer, calls conn.getAttribute(objectName, name) */
	public Object		getAttribute( String name )
							throws InstanceNotFoundException, ReflectionException,
							MBeanException, AttributeNotFoundException, IOException;
                           
    /** Direct access to the MBeanServer, calls conn.getAttributes(objectName, names) */
	public AttributeList	getAttributes( String[] names )
								throws InstanceNotFoundException, ReflectionException,
								IOException;
	
    /** Direct access to the MBeanServer, calls conn.setAttribute(objectName, attr) */
	public void				setAttribute( Attribute attr )
								throws InstanceNotFoundException, ReflectionException,
                         		MBeanException, AttributeNotFoundException, InvalidAttributeValueException,
                         		IOException;
                         		
    /** Direct access to the MBeanServer, calls conn.setAttributes(objectName, attrs) */
	public AttributeList	setAttributes( AttributeList attrs )
								throws InstanceNotFoundException, ReflectionException,
								IOException;

    /**  Direct access to the MBeanServer, calls conn.invoke(objectName, methodName, params, signature) */
    public Object     invoke(String methodName, Object[] params, String[] signature )
                        throws InstanceNotFoundException, MBeanException, ReflectionException, IOException;
}

