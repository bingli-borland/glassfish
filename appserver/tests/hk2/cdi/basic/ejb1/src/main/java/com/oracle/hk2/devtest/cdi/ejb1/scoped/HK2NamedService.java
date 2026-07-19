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


package com.oracle.hk2.devtest.cdi.ejb1.scoped;

import org.jvnet.hk2.annotations.Contract;

/**
 * This service will be named and injected into a field with a naked Named annotation
 * 
 * @author jwells
 */
@Contract
public interface HK2NamedService {
    public String getName();

}
