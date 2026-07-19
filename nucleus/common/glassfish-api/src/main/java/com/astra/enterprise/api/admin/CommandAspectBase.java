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

/**
 * Empty implementation of CommandAspectImpl.
 * 
 * @author andriy.zhdanov
 */
public class CommandAspectBase<T extends Annotation> implements CommandAspectImpl<T> {

    /**
     * {@inheritDoc}
     */
    @Override
    public void init(T ann, AdminCommand command, AdminCommandContext context,
            Job instance) {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void done(T ann, AdminCommand command, Job instance) {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AdminCommand createWrapper(T ann, CommandModel model,
	    AdminCommand command, ActionReport report) {
	return command;
    }

}
