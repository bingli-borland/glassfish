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


package com.astra.enterprise.deployment.admin;

import com.sun.enterprise.config.serverbeans.Applications;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoints;
import com.astra.enterprise.config.support.TargetType;
import com.astra.enterprise.config.support.CommandTarget;
import org.jvnet.hk2.annotations.Service;

import org.glassfish.hk2.api.PerLookup;

/**
 *
 * @author Jerome Dochez
 */
@Service(name="list-applications")
@I18n("list.applications")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@ExecuteOn(value={RuntimeType.DAS})
@TargetType(value={CommandTarget.DOMAIN, CommandTarget.DAS, CommandTarget.STANDALONE_INSTANCE, CommandTarget.CLUSTER})
@RestEndpoints({
    @RestEndpoint(configBean=Applications.class,
        opType=RestEndpoint.OpType.GET, 
        path="list-applications", 
        description="List Applications")
})
public class ListApplicationsCommand extends ListComponentsCommand {

    public void execute(AdminCommandContext context) {
        super.execute(context);
    }
}
