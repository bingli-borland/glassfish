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


package com.astra.enterprise.api.admin;

import java.lang.annotation.Annotation;

import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.Job;
import org.jvnet.hk2.annotations.Contract;

/**
 * Interface for defining aspects for AdminCommands. This is used with the 
 * CommandAspect annotation to implement an annotation that can be used to
 * add functionality around commands.  See the @Async annotation for
 * an example of how this is used.
 *
 * See empty CommandAspectBase implementation to extend.
 * 
 * @author andriy.zhdanov
 *
 * @param <T> aspect annotation.
 */
@Contract
public interface CommandAspectImpl<T extends Annotation> {

    /**
     * Execute when command is just completely initialized, i..e
     * injected with parameters.
     */
    void init(T ann, AdminCommand command, AdminCommandContext context, Job instance);

    /**
     * Execute when command is finished successfully or not.
     */
    void done(T ann, AdminCommand command, Job instance);
    
    /**
     * This methods can be used to wrap generic functionality around command execute.
     */
    AdminCommand createWrapper(T ann, CommandModel model,
            AdminCommand command, ActionReport report);
}
