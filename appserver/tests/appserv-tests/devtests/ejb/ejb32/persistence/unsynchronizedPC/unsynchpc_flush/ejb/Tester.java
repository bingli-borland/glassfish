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


package com.sun.s1asdev.ejb.ejb32.persistence.unsynchronizedPC.unsynchpc_flush.ejb;

import javax.ejb.Remote;

@Remote
public interface Tester {
    public boolean flushBeforeJoin();
    
    public boolean flushAfterJoin();
    
    public void autoFlushByProvider(String name);
    
    public boolean isPersonFound(String name);
}
