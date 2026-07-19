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


package com.sun.enterprise.admin.cli.remote;
import com.sun.enterprise.admin.remote.RemoteRestAdminCommand;
import com.sun.enterprise.admin.remote.sse.GfSseInboundEvent;
import com.sun.enterprise.universal.i18n.LocalStringsImpl;
import com.sun.enterprise.util.StringUtils;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommandEventBroker;
import com.astra.enterprise.api.admin.AdminCommandState;


/**
 * Whenever a command is executed with --detach
 * this class will close the Server Sent Events for
 * detached commands and give a job id.
 *
 * @author Bhakti Mehta
 */
public class DetachListener implements AdminCommandEventBroker.AdminCommandListener<GfSseInboundEvent> {
    
    private static final LocalStringsImpl strings =
            new LocalStringsImpl(DetachListener.class);

    private final Logger logger;
    private final RemoteRestAdminCommand rac;
    private final boolean terse;

    public DetachListener(Logger logger, RemoteRestAdminCommand rac, boolean terse) {
        this.logger = logger;
        this.rac = rac;
        this.terse = terse;
    }

    @Override
    public void onAdminCommandEvent(String name, GfSseInboundEvent event) {
        try {
            AdminCommandState acs = event.getData(AdminCommandState.class, "application/json");
            String id = acs.getId();
            if (StringUtils.ok(id)) {
                if (terse) {
                    rac.closeSse(id, ActionReport.ExitCode.SUCCESS);
                } else {
                    rac.closeSse(strings.get("detach.jobid", id), ActionReport.ExitCode.SUCCESS);
                }
            } else {
                logger.log(Level.SEVERE, strings.getString("detach.noid", "Command was started but id was not retrieved. Can not detach."));
            }
        } catch (IOException ex) {
            logger.log(Level.SEVERE, null, ex);
        }
    }

}
