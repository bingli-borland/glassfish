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


 package com.sun.enterprise.deployment;

import com.astra.enterprise.deployment.common.Descriptor;

import java.util.Set;

/**
 * connector1.5
 * <!ELEMENT messagelistener (messagelistener-type, 
 *           activationspec)>
 *
 * @author Sheetal Vartak
 */
public class MessageListener extends Descriptor {

    
    private String msgListenerType;
    private String activationSpecClass;
    private Set configProperties;
    private Set requiredConfigProperties;

    //default constructor
    public MessageListener() {
	this.configProperties = new OrderedSet();
	this.requiredConfigProperties = new OrderedSet();
    }

   

    public String getMessageListenerType() {
	return msgListenerType;
    }

    public void setMessageListenerType(String msgListenerType) {
	this.msgListenerType = msgListenerType;
    }

    public String getActivationSpecClass() {
	return activationSpecClass;
    }

    public void setActivationSpecClass(String activationSpecClass) {
	this.activationSpecClass = activationSpecClass;
    }

     
    /** add a connector-configProperty to the set
     */
    public void addConfigProperty(ConnectorConfigProperty configProperty) {
	this.configProperties.add(configProperty);
    }
    
    /** remove a connector-configProperty from the set
     */ 
    public void removeConfigProperty(ConnectorConfigProperty configProperty) {
	this.configProperties.remove(configProperty);
    }

    /** Set of ConnectorConfigProperty 
     */
    public Set getConfigProperties() {
        return configProperties;
    }

    /** add a configProperty to the set
     */
    public void addRequiredConfigProperty(EnvironmentProperty configProperty) {
	this.requiredConfigProperties.add(configProperty);
    }

    /** remove a configProperty from the set
     */
    public void removeRequiredConfigProperty(EnvironmentProperty configProperty) {
	this.requiredConfigProperties.remove(configProperty);
    }

    /** Set of EnvironmentProperty
     */
    public Set getRequiredConfigProperties() {
        return requiredConfigProperties;
    }

    //return the msg listener name
    //FIXME.  No longer valid.  Use messagelistener-type instead of name
    public String getMessageListenerName() {
        throw new UnsupportedOperationException();
    }

    //set the msg listener name
    //FIXME.  No longer valid.  Use messagelistener-type instead of name
    public void setMessageListenerName(String msgListenerName) {
        throw new UnsupportedOperationException();
    }    
  }
