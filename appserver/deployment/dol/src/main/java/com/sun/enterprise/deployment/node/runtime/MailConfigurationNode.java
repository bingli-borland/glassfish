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


package com.sun.enterprise.deployment.node.runtime;

import com.sun.enterprise.deployment.MailConfiguration;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;

/**
 * This node handles the runtime deployment descriptor tag 
 * mail-configuration.  Or at least it would, if there were
 * such a tag.  As far as I can tell, there isn't, and this
 * class is never used.
 */
public class MailConfigurationNode extends DeploymentDescriptorNode {

    private String name = null;
    private String mail_from = null;
    private String mail_host = null;
    
    /**
     * receives notification of the value for a particular tag
     * 
     * @param element the xml element
     * @param value it's associated value
     */
    public void setElementValue(XMLElement element, String value) {
        if (RuntimeTagNames.NAME.equals(element.getQName())) {
            name = value;
        } else  if (RuntimeTagNames.MAIL_FROM.equals(element.getQName())) {
            mail_from = value;
        } else  if (RuntimeTagNames.MAIL_HOST.equals(element.getQName())) {
            mail_host = value;
        }
    }
        
    /**
     * notification of the end of XML parsing for this node
     */
    public void postParsing() {
        getParentNode().addDescriptor(new MailConfiguration(name, mail_from, mail_host));                    
    }
}
