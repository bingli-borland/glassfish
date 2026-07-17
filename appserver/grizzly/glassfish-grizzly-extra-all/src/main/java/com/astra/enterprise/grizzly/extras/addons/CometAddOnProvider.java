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


package com.astra.enterprise.grizzly.extras.addons;

import org.glassfish.grizzly.comet.CometAddOn;
import org.glassfish.grizzly.http.server.AddOn;
import org.jvnet.hk2.annotations.ContractsProvided;
import org.jvnet.hk2.annotations.Service;

/**
 * Comet service.
 *
 * @author Alexey Stashok
 */
@Service(name="comet")
@ContractsProvided({CometAddOnProvider.class, AddOn.class})
public class CometAddOnProvider extends CometAddOn {
}
