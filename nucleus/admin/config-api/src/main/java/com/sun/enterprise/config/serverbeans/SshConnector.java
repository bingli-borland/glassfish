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


package com.sun.enterprise.config.serverbeans;

import com.astra.enterprise.api.Param;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;

import java.beans.PropertyVetoException;

/**
 * A cluster defines a homogeneous set of server instances that share the same
 * applications, resources, and configuration.
 */
@Configured
public interface SshConnector extends ConfigBeanProxy {

    /**
      * Gets the value of the sshport property.
      *
      * @return possible object is
      *         {@link String }
      */
     @Attribute(defaultValue="22")
      String getSshPort();

     /**
      * Sets the value of the sshport property.
      *
      * @param value allowed object is
      *              {@link String }
      */
     @Param(name="sshport", optional=true, defaultValue="22")
      void setSshPort(String value) throws PropertyVetoException;
       /**
      * Gets the value of the sshhost property.
      *
      * @return possible object is
      *         {@link String }
      */
     @Attribute
      String getSshHost();

     /**
      * Sets the value of the sshhost property.
      *
      * @param value allowed object is
      *              {@link String }
      */
     @Param(name="sshnodehost", optional=true)
      void setSshHost(String value) throws PropertyVetoException;

     @Element
    SshAuth getSshAuth();

    void setSshAuth(SshAuth auth);
}
