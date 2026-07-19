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


package com.astra.enterprise.security.services.provider.authorization;

import java.beans.PropertyVetoException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import com.astra.enterprise.security.services.config.SecurityProviderConfig;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.types.Property;
import org.jvnet.hk2.config.types.PropertyBag;

import com.sun.enterprise.config.serverbeans.customvalidators.JavaClassName;

@Configured
public interface RoleMappingProviderConfig extends SecurityProviderConfig, PropertyBag {

	/**
	 * Gets the class name of the role provider.
	 */
	@Attribute(required=false)
	@NotNull
	@JavaClassName
	public String getProviderClass();
	public void setProviderClass(String value) throws PropertyVetoException;

	/**
	 * Indicates if the provider supports role deployment.
	 */
	@Attribute(defaultValue = "true")
	boolean getSupportRoleDeploy();
	void setSupportRoleDeploy(boolean value) throws PropertyVetoException;

	/**
	 * Gets the version of the provider.
	 */
	@Attribute(required=false)
	String getVersion();
	void setVersion(String value) throws PropertyVetoException;

	/**
	 * Gets the properties of the provider.
	 */
	@Element
	List<Property> getProperty();

	/**
	 * Gets the options of the provider.
	 */
	@DuckTyped
	Map<String,?> getProviderOptions();

	class Duck {
		/**
		 * Gets the options of the provider by looking at the properties.
		 */
		public static Map<String,?> getProviderOptions(RoleMappingProviderConfig config) {
			Map<String,String> providerOptions = new HashMap<String,String>();
			for (Property prop : config.getProperty()) {
				providerOptions.put(prop.getName(), prop.getValue());
			}
			return providerOptions;
		}
	}
}
