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


package com.sun.enterprise.config.modularity.tests;

import com.sun.enterprise.config.modularity.annotation.CustomConfiguration;
import com.sun.enterprise.config.modularity.customization.ConfigBeanDefaultValue;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.types.PropertyBag;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Masoud Kalali
 */

@Configured
@CustomConfiguration(baseConfigurationFileName = "simple-ext-type-one.xml", usesOnTheFlyConfigGeneration = true)
public interface SimpleExtensionThree extends SimpleConfigExtensionExtensionPoint, PropertyBag {
    @DuckTyped
    public List<ConfigBeanDefaultValue> getDefaultValues(String runtimeType);

    class Duck {
        public static List<ConfigBeanDefaultValue> getDefaultValues( String runtimeType) {
            //decide what to do depending on the runtime...
            ConfigBeanDefaultValue defaultValue = new ConfigBeanDefaultValue("domain", "some.class.name", "<xml-doc></xml-doc>", false, null);
            List<ConfigBeanDefaultValue> vals = new ArrayList<ConfigBeanDefaultValue>();
            vals.add(defaultValue);
            return vals;
        }
    }
}
