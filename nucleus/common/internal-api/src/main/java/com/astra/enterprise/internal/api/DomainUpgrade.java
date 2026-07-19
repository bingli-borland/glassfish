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


package com.astra.enterprise.internal.api;

import org.jvnet.hk2.annotations.*;

/**
 * Such service implementations are invoked when the domain directory
 * is upgraded following a upgrade event.
 *
 * At the time of execution, the configuration file (domain.xml) has
 * been upgraded but the deployed applications have not been redeployed
 * yet.
 *
 * @author Jerome Dochez
 */
@Contract
public interface DomainUpgrade {
    // tag interface, implementations should rely on postConstruct
    // for behaviour.
}
