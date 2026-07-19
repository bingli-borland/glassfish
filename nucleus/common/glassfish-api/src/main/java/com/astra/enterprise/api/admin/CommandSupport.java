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
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;

import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.Job;
import com.astra.enterprise.api.admin.WrappedAdminCommand;
import org.glassfish.hk2.api.ServiceLocator;

/**
 * Utility class for command framework. Currently it just provides hooks for
 * command runner, to extend command functionality using aspects. It might be
 * extended in future with more listeners for command life cycle phases, and
 * additional utility methods. This class is in development and is subject
 * to change.
 * 
 * @author andriy.zhdanov
 * 
 */
public final class CommandSupport {

    /**
     * Get parameter value for a command.
     * 
     * @param command
     * @param name parameter name
     * 
     * @return parameter value or null in case of any problem.
     */
    public static String getParamValue(AdminCommand command, String name) {
        return getParamValue(command, name, String.class);
    }

    /**
     * Get parameter value for a command.
     * 
     * @param command
     * @param name parameter name
     * @param paramType expected return type
     * 
     * @return parameter value or null in case of any problem.
     */
    public static <T> T getParamValue(AdminCommand command, String name, Class<T> paramType) {
        AdminCommand unwrappedCommand = getUnwrappedCommand(command);
        Class<?> commandClass = unwrappedCommand.getClass(); 
        for (final Field field : commandClass.getDeclaredFields()) {
            Param param = field.getAnnotation(Param.class);
            if (param != null && name.equals(CommandModel.getParamName(param, field))) {
                if (!paramType.isAssignableFrom(field.getType())) {
                    break; // return null
                }
                try {
                    AccessController.doPrivileged(new PrivilegedAction<Object>() {

                        @Override
                        public Object run() {
                            field.setAccessible(true);
                            return null;
                        }
                    });
                    Object value = field.get(unwrappedCommand);
                    return paramType.cast(value);
                } catch (IllegalAccessException e) {
                        throw new RuntimeException("Unexpected error", e);
                }
            }
        }
        return null;
    }

    /**
     * Execute aspects when command is just completely initialized, i..e
     * injected with parameters.
     */
    public static void init(final ServiceLocator serviceLocator,
        final AdminCommand command,
            final AdminCommandContext context,
            final Job instance) {

        processAspects(serviceLocator, command, new Function() {
            @Override
            public AdminCommand apply(Annotation a,
                    CommandAspectImpl<Annotation> aspect,
                    AdminCommand command) {
                aspect.init(a, command, context, instance);
                return command;
            }
        });
    }

    /**
     * Execute aspects when command is finished successfully or not.
     */
    public static void done(final ServiceLocator serviceLocator,
        final AdminCommand command,
            final Job instance, boolean isNotify) {

        processAspects(serviceLocator, command, new Function() {
            @Override
            public AdminCommand apply(Annotation a,
                    CommandAspectImpl<Annotation> aspect,
                    AdminCommand command) {
                aspect.done(a, command, instance);
                return command;
            }
        });
        if (isNotify) {
            CommandAspectFacade commandAspectFacade = serviceLocator.getService(CommandAspectFacade.class);
            if (commandAspectFacade != null)
                commandAspectFacade.done(command, instance);
        }
    }


    public static void done(final ServiceLocator serviceLocator,
            final AdminCommand command,
                final Job instance) {
        done(serviceLocator, command, instance,false);
    }


    /**
     * Execute wrapping aspects, see {@link com.astra.enterprise.api.AsyncImpl} for example.
     */
    public static AdminCommand createWrappers(final ServiceLocator serviceLocator,
        final CommandModel model,
        final AdminCommand command,
            final ActionReport report) {

        return processAspects(serviceLocator, command, new Function() {
            @Override
            public AdminCommand apply(Annotation a,
                CommandAspectImpl<Annotation> cai,
                AdminCommand command) {
                return cai.createWrapper(a, model, command, report);
            }
        });
    }

    private static AdminCommand processAspects(ServiceLocator serviceLocator,
        AdminCommand command, Function function) {

        Annotation annotations[] = getUnwrappedCommand(command).getClass().getAnnotations();
        // TODO: annotations from wrapper class
        for (Annotation a : annotations) {
            CommandAspect ca = a.annotationType().getAnnotation(CommandAspect.class);
            if (ca != null) {
                CommandAspectImpl<Annotation> cai =
                        serviceLocator.<CommandAspectImpl<Annotation>>getService(ca.value());
                command = function.apply(a, cai, command);
            }
        }

        return command;
    }

    // Get root of wrapped command.
    private static AdminCommand getUnwrappedCommand(AdminCommand wrappedCommand) {
        if (wrappedCommand instanceof WrappedAdminCommand) {
            return ((WrappedAdminCommand)wrappedCommand).getWrappedCommand();
        }
        return wrappedCommand;
    }

    private interface Function {
        public AdminCommand apply(Annotation ca, CommandAspectImpl<Annotation> cai, AdminCommand object);
    }

}
