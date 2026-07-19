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


package com.sun.enterprise.web.jsp;

import com.sun.enterprise.web.VirtualServer;
import com.sun.enterprise.web.WebModule;
import org.glassfish.jsp.api.JspProbeEmitter;
import com.astra.enterprise.web.admin.monitor.JspProbeProvider;

/**
 * Implementation of JspProbeEmitter interface that delegates each probe
 * event to the JspProbeProvider.
 *
 * @author jluehe
 */
public class JspProbeEmitterImpl implements JspProbeEmitter {

    private String monitoringNodeName;

    // The id of the virtual server on which the web module has been
    // deployed
    private String vsId;

    private JspProbeProvider jspProbeProvider;

    /**
     * Constructor.
     *
     * @param webModule the web module on whose behalf this
     * JspProbeEmitterImpl emits jsp related probe events
     */
    public JspProbeEmitterImpl(WebModule webModule) {
        this.monitoringNodeName = webModule.getMonitoringNodeName();
        if (webModule.getParent() != null) {
            this.vsId = ((VirtualServer) webModule.getParent()).getID();
        }
        this.jspProbeProvider = webModule.getWebContainer().getJspProbeProvider();
    }

    public void jspLoadedEvent(String jspUri) {
        jspProbeProvider.jspLoadedEvent(jspUri, monitoringNodeName, vsId);
    }

    public void jspReloadedEvent(String jspUri) {
        jspProbeProvider.jspReloadedEvent(jspUri, monitoringNodeName, vsId);
    }

    public void jspDestroyedEvent(String jspUri) {
        jspProbeProvider.jspDestroyedEvent(jspUri, monitoringNodeName, vsId);
    }

    public void jspErrorEvent(String jspUri) {
        jspProbeProvider.jspErrorEvent(jspUri, monitoringNodeName, vsId);
    }
}
