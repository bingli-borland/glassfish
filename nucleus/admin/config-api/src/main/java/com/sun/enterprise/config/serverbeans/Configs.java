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

import java.util.List;

import com.astra.enterprise.api.I18n;
import com.astra.enterprise.config.support.Create;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;


@Configured
public interface Configs extends ConfigBeanProxy {
    /**
     * Gets the value of the config property. <p/> <p/> This accessor method returns a reference to the live list, not a
     * snapshot. Therefore any modification you make to the returned list will be present inside the JAXB object. This
     * is why there is not a <CODE>set</CODE> method for the config property. <p/> <p/> For example, to add a new item,
     * do as follows:
     * <pre>
     *    getConfig().add(newItem);
     * </pre>
     * <p/> <p/> <p/> Objects of the following type(s) are allowed in the list {@link Config }
     */
    @Create(value="_create-config", i18n=@I18n("create.config.command"))
    @Element(required=true)
    List<Config> getConfig();

    @DuckTyped
    Config getConfigByName(String name);

    public class Duck {
        public static Config getConfigByName(Configs target, String name) {
            for (Config c : target.getConfig()) {
                if (c.getName().equals(name)) {
                    return c;
                }
            }
            return null;
        }
    }
}
