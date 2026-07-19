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


package com.astra.enterprise.web.plugin.common;

import com.astra.enterprise.web.config.serverbeans.WebModuleConfig;
import com.astra.enterprise.web.config.serverbeans.ContextParam;
import com.sun.enterprise.config.serverbeans.Application;
import java.text.MessageFormat;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 *
 * @author tjquinn
 */
@Service(name="list-web-context-param")
@I18n("listWebContextParam.command")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@RestEndpoints({
    @RestEndpoint(configBean=Application.class,
        opType=RestEndpoint.OpType.GET, 
        path="list-web-context-param", 
        description="list-web-context-param",
        params={
            @RestParam(name="name", value="$parent")
        })
})
public class ListWebContextParamCommand extends WebModuleConfigCommand {
    @Param(name="name",optional=true)
    private String name;

    public void execute(AdminCommandContext context) {
        ActionReport report = context.getActionReport();

        WebModuleConfig config = webModuleConfig(report);
        if (config == null) {
            return;
        }

        ActionReport.MessagePart part = report.getTopMessagePart();
        final String format = localStrings.getLocalString(
                "listWebContextParamFormat", "{0} = {1} ignoreDescriptorItem={2} //{3}");
        int reported = 0;
        for (ContextParam param : config.contextParamsMatching(name)) {
            ActionReport.MessagePart childPart = part.addChild();
            childPart.setMessage(MessageFormat.format(format,
                    param.getParamName(),
                    param.getParamValue(),
                    param.getIgnoreDescriptorItem(),
                    descriptionValueOrNotSpecified(param.getDescription())));
            reported++;
        }
        succeed(report, "listSummary",
                "Reported {0,choice,0#no {1} settings|1#one {1} setting|1<{0,number,integer} {1} settings}",
                reported, "context-param");
    }
}
