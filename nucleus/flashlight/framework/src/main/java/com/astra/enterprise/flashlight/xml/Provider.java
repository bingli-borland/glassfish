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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight.xml;

import java.util.*;

/**
 *
 * @author Mahesh Meswani
 */
public class Provider {
    private String moduleProviderName = null;
    private String moduleName = null;
    private String probeProviderName = null;
    private String probeProviderClass = null;
    private List<XmlProbe> probes = null;

    public String getModuleName() {
        return moduleName;
    }

    public String getModuleProviderName() {
        return moduleProviderName;
    }

    public String getProbeProviderName() {
        return probeProviderName;
    }

    public String getProbeProviderClass() {
        return probeProviderClass;
    }

    public List<XmlProbe> getProbes() {
        return probes;
    }

    public Provider(String moduleProviderName, String moduleName,
                    String probeProviderName, String providerClass,
                    List<XmlProbe> probes) {
        this.moduleProviderName = moduleProviderName;
        this.moduleName = moduleName;
        this.probeProviderName = probeProviderName;
        this.probeProviderClass = providerClass;
        this.probes = probes;

    }

    @Override
    public String toString() {
        StringBuilder probeStr = new StringBuilder();
        probeStr.append("moduelProviderName=")
                .append(moduleProviderName)
                .append(" moduleName=")
                .append(moduleName)
                .append(" probeProvidername=")
                .append(probeProviderName)
                .append(" probeProviderClass=")
                .append(probeProviderClass);
        for (XmlProbe probe : probes) {
            probeStr.append("\n    ").append(probe.toString());
        }
        return (probeStr.toString());
    }
}
