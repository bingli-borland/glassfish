/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package org.jvnet.hk2.config;

/**
 * Transactional callback
 * 
 * @author jwells
 *
 * @param <T>
 */
public interface TransactionCallBack<T> {
    /**
     * Is performed after the action has been completed
     * 
     * @param param
     * @throws TransactionFailure
     */
    public void performOn(T param) throws TransactionFailure;
}
