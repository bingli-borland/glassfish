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


package com.astra.enterprise.persistence.ejb.entitybean.container.spi;

/**
 * Helper interface for CascadeDelete operations
 *
 * @author mvatkina
 */
public interface CascadeDeleteNotifier
{

    public void setCascadeDeleteAfterSuperEJBRemove(boolean value);
}
