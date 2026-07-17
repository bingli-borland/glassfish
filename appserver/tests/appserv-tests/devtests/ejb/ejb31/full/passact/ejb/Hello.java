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


package com.acme;

import javax.ejb.Remote;
import java.util.concurrent.Future;
import javax.ejb.Asynchronous;

@Remote
public interface Hello {

    String hello();

    boolean passivatedAndActivated();

}
