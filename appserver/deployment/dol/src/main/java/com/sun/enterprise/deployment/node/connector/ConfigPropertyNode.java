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


package com.sun.enterprise.deployment.node.connector;

import com.sun.enterprise.deployment.*;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.DescriptorFactory;
import com.sun.enterprise.deployment.xml.ConnectorTagNames;
import com.astra.enterprise.deployment.common.Descriptor;
import org.w3c.dom.Node;

import java.util.Iterator;
import java.util.Map;

/**
 * This node is responsible for handling the Connector DTD related config-property XML tag
 *
 * @author  Sheetal Vartak
 * @version 
 */
public class ConfigPropertyNode extends DeploymentDescriptorNode {

    private ConnectorConfigProperty config = null;

   /**
     * all sub-implementation of this class can use a dispatch table to map xml element to
     * method name on the descriptor class for setting the element value. 
     *  
     * @return the map with the element name as a key, the setter method as a value
     */    
    protected Map getDispatchTable() {    
        Map table = super.getDispatchTable();
        table.put(ConnectorTagNames.CONFIG_PROPERTY_NAME, "setName");
        table.put(ConnectorTagNames.CONFIG_PROPERTY_VALUE, "setValue");
        table.put(ConnectorTagNames.CONFIG_PROPERTY_TYPE, "setType");        
        table.put(ConnectorTagNames.CONFIG_PROPERTY_SUPPORTS_DYNAMIC_UPDATES, "setSupportsDynamicUpdates");        
        table.put(ConnectorTagNames.CONFIG_PROPERTY_IGNORE, "setIgnore");
        table.put(ConnectorTagNames.CONFIG_PROPERTY_CONFIDENTIAL, "setConfidential");
        return table;
    }    

    /**
    * @return the descriptor instance to associate with this XMLNode
    */    
    public Object getDescriptor() {
        if (config == null) {
            config = (ConnectorConfigProperty) DescriptorFactory.getDescriptor(getXMLPath());
        } 
        return config;
    } 

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node for the DOM tree
     * @param the descriptor to write
     * @return the DOM tree top node
     */    
    public Node writeDescriptor(Node parent, Descriptor descriptor) {

        if (! (descriptor instanceof ConnectorDescriptor) && 
	    ! (descriptor instanceof AdminObject) && 
	    ! (descriptor instanceof ConnectionDefDescriptor) &&
	    ! (descriptor instanceof OutboundResourceAdapter) &&
        ! (descriptor instanceof MessageListener) )  {
            throw new IllegalArgumentException(getClass() + " cannot handle descriptors of type " + descriptor.getClass());
        }
	Iterator configProps = null;
	if (descriptor instanceof ConnectorDescriptor) {
	    configProps = ((ConnectorDescriptor)descriptor).getConfigProperties().iterator();
	} else if (descriptor instanceof ConnectionDefDescriptor) {
	    configProps = ((ConnectionDefDescriptor)descriptor).getConfigProperties().iterator();
	} else if (descriptor instanceof AdminObject) {
	    configProps = ((AdminObject)descriptor).getConfigProperties().iterator();
	} else if (descriptor instanceof OutboundResourceAdapter) {
	    configProps = ((OutboundResourceAdapter)descriptor).getConfigProperties().iterator();
	} else if (descriptor instanceof MessageListener){
        configProps = ((MessageListener)descriptor).getConfigProperties().iterator();
    }
	//config property info
        if (configProps != null) {
          for (;configProps.hasNext();) {
	    ConnectorConfigProperty config = (ConnectorConfigProperty) configProps.next();
	    Node configNode = appendChild(parent, ConnectorTagNames.CONFIG_PROPERTY);
	    writeLocalizedDescriptions(configNode, config);  
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_NAME, config.getName());  
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_TYPE, config.getType());  
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_VALUE, config.getValue());  
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_IGNORE, String.valueOf(config.isIgnore()));
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_SUPPORTS_DYNAMIC_UPDATES,
                            String.valueOf(config.isSupportsDynamicUpdates()));
	    appendTextChild(configNode, ConnectorTagNames.CONFIG_PROPERTY_CONFIDENTIAL,
                            String.valueOf(config.isConfidential()));
          }
        }
	return parent;
    }
}
