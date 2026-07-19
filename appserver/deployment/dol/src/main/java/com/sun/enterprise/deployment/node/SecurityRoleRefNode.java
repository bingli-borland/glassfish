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
 * SecurityRoleRefNode.java
 *
 * Created on January 24, 2002, 4:57 PM
 */

package com.sun.enterprise.deployment.node;

import java.util.Map;

import com.sun.enterprise.deployment.RoleReference;
import com.sun.enterprise.deployment.xml.TagNames;
import org.w3c.dom.Node;

/**
 * This class handles the DD xml security-role-ref tag
 *
 * @author  Jerome Dochez
 * @version 
 */
public class SecurityRoleRefNode extends DeploymentDescriptorNode<RoleReference> {

    private RoleReference descriptor;

    @Override
    public RoleReference getDescriptor() {
        if (descriptor == null) descriptor = new RoleReference();
        return descriptor;
    }

    @Override
    protected Map getDispatchTable() {
        // no need to be synchronized for now
        Map table = super.getDispatchTable();
        table.put(TagNames.ROLE_NAME, "setName");
        table.put(TagNames.ROLE_LINK, "setValue");            
        return table;
    }

    @Override
    public Node writeDescriptor(Node parent, String nodeName, RoleReference roleRef) {
        Node subNode = super.writeDescriptor(parent, nodeName, roleRef);

        writeLocalizedDescriptions(subNode, roleRef);        

        appendTextChild(subNode, TagNames.ROLE_NAME, roleRef.getName());                   
        appendTextChild(subNode, TagNames.ROLE_LINK, roleRef.getValue());                  
        return subNode;
    }
}
