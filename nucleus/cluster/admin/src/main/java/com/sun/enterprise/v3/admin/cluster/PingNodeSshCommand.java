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


package com.sun.enterprise.v3.admin.cluster;

import com.sun.enterprise.config.serverbeans.Node;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.*;
import javax.inject.Inject;


import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 * Remote AdminCommand to validate the connection to an SSH node.
 *
 * @author Joe Di Pol
 */
@Service(name = "ping-node-ssh")
@I18n("ping.node.ssh")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@ExecuteOn({RuntimeType.DAS})
@RestEndpoints({
    @RestEndpoint(configBean=Node.class,
        opType=RestEndpoint.OpType.GET, 
        path="ping-node-ssh", 
        description="ping-node-ssh",
        params={
            @RestParam(name="id", value="$parent")
        })
})
public class PingNodeSshCommand extends PingNodeRemoteCommand {
    @Override
    public void execute(AdminCommandContext context) {
        executeInternal(context);
    }

    /**
     *
     * @param node the node of interest
     * @return null if all-OK, otherwise return an error message
     */
    @Override
    protected String validateSubType(Node node) {
        if (!NodeUtils.isSSHNode(node)) {
            return Strings.get("notSshNode", name);
        }
        return null;
    }
}
