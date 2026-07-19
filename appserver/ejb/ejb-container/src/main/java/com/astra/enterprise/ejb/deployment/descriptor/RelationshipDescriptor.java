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


package com.astra.enterprise.ejb.deployment.descriptor;

import com.astra.enterprise.deployment.common.Descriptor;


/** 
 * This class contains information about relationships between
 * EJB2.0 CMP EntityBeans.
 * It represents information in the <ejb-relation> XML element.
 *
 * @author Sanjeev Krishnan
 */

public final class RelationshipDescriptor extends Descriptor {

    private RelationRoleDescriptor source;  // descriptor for source role
    private RelationRoleDescriptor sink; // descriptor for sink role

    private boolean isBidirectional = true;

    public boolean isOneOne() {
	return (!source.getIsMany() && !sink.getIsMany()); 
    }
    
    public boolean isOneMany() {
	return (!source.getIsMany() && sink.getIsMany()); 
    }
    
    public boolean isManyOne() {
	return (source.getIsMany() && !sink.getIsMany()); 
    }
    
    public boolean isManyMany() {
	return (source.getIsMany() && sink.getIsMany()); 
    }

    /**
     * Checks whether an EjbCMPEntityDescriptor
     * is a participant in this relationship.
     */
    public boolean hasParticipant(Descriptor desc) {
        return ( (source.getOwner() == desc) || (sink.getOwner() == desc) );
    }

    public RelationRoleDescriptor getSource()
    {  
	return source;  
    }
    public void setSource(RelationRoleDescriptor source)
    {  
	this.source = source;  
    }

    public void setSink(RelationRoleDescriptor sink)
    {
	this.sink = sink;
    }
    public RelationRoleDescriptor getSink()
    {
	return sink;
    }

    public void setIsBidirectional(boolean isBidirectional)
    {
	this.isBidirectional = isBidirectional;
    }
    public boolean getIsBidirectional()
    {
	return isBidirectional;
    }

    @Override
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("From EJB ").append(getSource().getName()
           ).append(" cmr field : ").append(getSource().getCMRField()
           ).append("(").append(getSource().getCMRFieldType()).append(")  to EJB ").append(getSink().getName()
           ).append(" isMany ").append(getSource().getIsMany()
           ).append(" cascade-delete ").append(getSource().getCascadeDelete());
    }
}
