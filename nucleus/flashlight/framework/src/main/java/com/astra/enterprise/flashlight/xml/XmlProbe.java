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
public class XmlProbe {
    String probeName = null;
    String probeMethod = null;
    List<XmlProbeParam> probeParams = null;
    boolean hasSelf = false;
    boolean isHidden = false;
    boolean stateful = false;
    boolean statefulReturn = false;
    boolean statefulException = false;
    String profileNames = null;

    public String getProbeName() {
        return probeName;
    }

    public String getProbeMethod() {
        return probeMethod;
    }

    public List<XmlProbeParam> getProbeParams() {
        return probeParams;
    }

    public boolean hasSelf() {
        return hasSelf;
    }

    public boolean isHidden() {
        return isHidden;
    }

    public boolean getStateful() { return stateful; }
    public boolean getStatefulReturn() { return statefulReturn; }
    public boolean getStatefulException() { return statefulException; }
    public String getProfileNames() { return profileNames; } 

    public XmlProbe(String probeName, String method, List<XmlProbeParam> params, boolean hasSelf, boolean isHidden) {
        this.probeName = probeName;
        probeMethod = method;
        probeParams = params;
        this.hasSelf = hasSelf;
        this.isHidden = isHidden;
    }

    public XmlProbe(String probeName, String method, List<XmlProbeParam> params, boolean hasSelf, boolean isHidden,
            boolean isStateful, boolean statefulReturn, boolean statefulException, String profileNames) {
        this.probeName = probeName;
        probeMethod = method;
        probeParams = params;
        this.hasSelf = hasSelf;
        this.isHidden = isHidden;
        this.stateful = isStateful;
        this.statefulReturn = statefulReturn;
        this.statefulException = statefulException;
        this.profileNames = profileNames;
    }

    @Override
    public String toString() {
        final StringBuilder paramsStr = new StringBuilder("     \n");
        for (XmlProbeParam param : probeParams) {
            paramsStr.append("         , Param ").append(param.toString());
        }
        return (" Probe name = " + probeName +
                " , method = " + probeMethod + paramsStr.toString());
    }
}
