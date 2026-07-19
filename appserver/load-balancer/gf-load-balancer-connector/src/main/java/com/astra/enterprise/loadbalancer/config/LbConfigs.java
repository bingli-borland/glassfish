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


package com.astra.enterprise.loadbalancer.config;

import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.config.support.*;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.DuckTyped;

import java.util.List;

import com.sun.enterprise.config.serverbeans.DomainExtension;

/**
 *
 */

/* @XmlType(name = "", propOrder = {
    "lbConfig"
}) */

@Configured
public interface LbConfigs extends ConfigBeanProxy, DomainExtension {


    /**
     * Gets the value of the lbConfig property.
     * <p/>
     * <p/>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the lbConfig property.
     * <p/>
     * <p/>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLbConfig().add(newItem);
     * </pre>
     * <p/>
     * <p/>
     * <p/>
     * Objects of the following type(s) are allowed in the list
     * {@link LbConfig }
     */
    @Element
    @Create(value="create-http-lb-config", decorator=LbConfig.Decorator.class,
            cluster=@com.astra.enterprise.api.admin.ExecuteOn(value = RuntimeType.DAS),
            i18n=@I18n("create.http.lb.config.command"))
    @Delete(value="delete-http-lb-config", resolver= TypeAndNameResolver.class,
            decorator=LbConfig.DeleteDecorator.class,
            i18n=@I18n("delete.http.lb.config.command"))
    public List<LbConfig> getLbConfig();

    /**
     * Return the lb config with the given name, or null if no such lb config exists.
     *
     * @param   name    the name of the lb config
     * @return          the LbConfig object, or null if no such lb config
     */
    
    @DuckTyped
    public LbConfig getLbConfig(String name);

    class Duck {
        public static LbConfig getLbConfig(LbConfigs instance, String name) {
            for (LbConfig lbconfig : instance.getLbConfig()) {
                if (lbconfig.getName().equals(name)) {
                    return lbconfig;
                }
            }
            return null;
        }
    }  
}
