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


package com.astra.enterprise.api;

import java.text.MessageFormat;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandAspectBase;
import com.astra.enterprise.api.admin.CommandModel;
import com.astra.enterprise.api.admin.WrappedAdminCommand;
import org.jvnet.hk2.annotations.Service;

/**
 * Implementation for the @Async command capability. 
 *
 * @author tmueller
 */
@Service
public class AsyncImpl extends CommandAspectBase<Async> {
    
    private static final Logger logger = Logger.getLogger(AsyncImpl.class.getName());
    private static final ResourceBundle strings = 
            ResourceBundle.getBundle("com/astra/enterprise/api/LocalStrings");
    
    @Override
    public WrappedAdminCommand createWrapper(final Async async, final CommandModel model, 
            final AdminCommand command, final ActionReport report) {
        return new WrappedAdminCommand(command) {

            @Override
            public void execute(final AdminCommandContext context) {
                Thread t = new Thread() {
                    @Override
                    public void run() {
                        try {
                            command.execute(context);
                        } catch (RuntimeException e) {
                            logger.log(Level.SEVERE, e.getMessage(), e);
                        }
                    }
                };
                t.setPriority(async.priority());
                t.start();

                report.setActionExitCode(ActionReport.ExitCode.SUCCESS);
                report.setMessage(MessageFormat.format(strings.getString("command.launch"),
                        model.getCommandName()));
            }
        };
    }
}
