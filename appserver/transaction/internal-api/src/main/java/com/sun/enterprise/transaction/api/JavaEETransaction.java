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


package com.sun.enterprise.transaction.api;

import org.jvnet.hk2.annotations.Contract;

import javax.persistence.EntityManagerFactory;
import javax.transaction.Transaction;
import java.util.Set;

import com.sun.enterprise.transaction.spi.TransactionalResource;

@Contract
public interface JavaEETransaction
    extends Transaction {

    public  SimpleResource getExtendedEntityManagerResource(EntityManagerFactory factory);

    public SimpleResource getTxEntityManagerResource(EntityManagerFactory factory);

    public void addTxEntityManagerMapping(EntityManagerFactory factory, SimpleResource em);

    public void addExtendedEntityManagerMapping(EntityManagerFactory factory, SimpleResource em);

    public void removeExtendedEntityManagerMapping(EntityManagerFactory factory);

    public <T> void setContainerData(T data);

    public <T> T getContainerData();

    public Set getAllParticipatingPools();

    public Set getResources(Object poolInfo);

    public TransactionalResource getLAOResource();

    public void setLAOResource(TransactionalResource h);

    public TransactionalResource getNonXAResource();

    public void setResources(Set resources, Object poolInfo);

    public boolean isLocalTx();

    public boolean isTimedOut();
}
