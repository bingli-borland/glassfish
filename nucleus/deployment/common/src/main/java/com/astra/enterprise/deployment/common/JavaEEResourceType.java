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


package com.astra.enterprise.deployment.common;

/**
 * Created with IntelliJ IDEA.
 * User: naman
 * Date: 5/9/12
 * Time: 2:33 PM
 * To change this template use File | Settings | File Templates.
 */
public enum JavaEEResourceType {
    /**
     * MSD: MailSessionDescriptor
     * DSD: DataSourceDefinitionDescriptor
     * DSDPOOL: DataSourceDefinitionDescriptor Pool
     * CFD: ConnectionFactoryDefinitionDescriptor
     * CFDPOOL: ConnectionFactoryDefinitionDescriptor Pool
     * JMSCFDD: JMSConnectionFactoryDefinitionDescriptor
     * JMSCFDDPOOL: JMSConnectionFactoryDefinitionDescriptor Pool
     * JMSDD: JMSDestinationDefinitionDescriptor
     * AODD: AdministeredObjectDefinitionDescriptor
     */
    MSD, DSD, DSDPOOL, CFD, CFDPOOL, JMSCFDD, JMSCFDDPOOL, JMSDD, AODD;
}
