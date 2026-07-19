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

import java.util.logging.Level;

import com.sun.enterprise.deployment.util.DOLUtils;

/**
 * A dummy implementation of the EjbDescriptor
 *
 */ 

public class DummyEjbDescriptor extends EjbDescriptor 
{
    public DummyEjbDescriptor() {
    }

    @Override
    public void setTransactionType(String transactionType) {
        DOLUtils.getDefaultLogger().log(Level.WARNING, "enterprise.deployment_dummy_set_trans_type", new Object[] {getName()});
    }

    @Override
    public String getContainerFactoryQualifier() {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getType() {
        return "Dummy";
    }

    @Override
    public void setType(String type) {
        DOLUtils.getDefaultLogger().log(Level.WARNING, "enterprise.deployment_dummy_set_type", new Object[] {getName()});
    }

    @Override
    public String getEjbTypeForDisplay() {
        return "Dummy";
    }
}
