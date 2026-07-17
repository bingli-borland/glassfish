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


package com.sun.s1asdev.ejb.ejb32.mdb.ejb;

import javax.ejb.Remote;
import java.util.List;

/**
 * @author David Blevins
 */
@Remote
public interface ResultsRemote {
    boolean awaitInvocations();
    List<String> getInvoked();
}
