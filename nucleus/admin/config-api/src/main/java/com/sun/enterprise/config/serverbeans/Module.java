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

import java.beans.PropertyVetoException;
import java.util.List;

import org.jvnet.hk2.config.types.PropertyBag;
import com.astra.enterprise.api.admin.config.Named;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;

/**
 * Tag Interface for any module
 *
 * @author Jerome Dochez
 */

@Configured
public interface Module extends Named, ConfigBeanProxy, PropertyBag {

    @Element("*")
    List<Engine> getEngines();

    @Element
    Resources getResources();

    void setResources(Resources resources) throws PropertyVetoException;

    @DuckTyped
    Engine getEngine(String snifferType);

    class Duck {

        public static Engine getEngine(Module instance, String snifferName) {
            for (Engine engine : instance.getEngines()) {
                if (engine.getSniffer().equals(snifferName)) {
                    return engine;
                }
            }
            return null;
        }
    }    

}
