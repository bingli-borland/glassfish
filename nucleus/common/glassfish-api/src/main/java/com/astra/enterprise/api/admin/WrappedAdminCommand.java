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

/**
 * Represents command wrapped with {@link CommandWrapperImpl}. It should be enough to wrap
 * command without an overhead. E.g.:
 * <code>
 * new WrappedAdminCommand(command) {
 *     public void execute(...
 * }
 * </code>
 * 
 * @author Andriy Zhdanov
 *
 */
public abstract class WrappedAdminCommand implements AdminCommand {
    private AdminCommand wrappedCommand;

    /**
     * Default constructor.
     * 
     * @param command Original command is was wrapped.
     */
    public WrappedAdminCommand(AdminCommand command) {
        wrappedCommand = command;
    }

    /**
     * Original command that was wrapped.
     * 
     * @return unwrapped command.
     */
    protected AdminCommand getWrappedCommand() {
        return wrappedCommand;
    }

    /**
     * Get root of wrapped command.
     * 
     * @return command.
     */
    protected AdminCommand getUnwrappedCommand() {
        AdminCommand unwrappedCommand = wrappedCommand;
        while (unwrappedCommand instanceof WrappedAdminCommand) {
            unwrappedCommand = ((WrappedAdminCommand)unwrappedCommand).getWrappedCommand();
        }
        return unwrappedCommand;
    }
}
