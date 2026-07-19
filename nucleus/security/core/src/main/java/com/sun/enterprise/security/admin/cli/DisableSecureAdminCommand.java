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


package com.sun.enterprise.security.admin.cli;

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.security.SecurityLoggerInfo;

import java.util.Iterator;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.AccessRequired;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoints;
import com.astra.enterprise.api.admin.RuntimeType;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 * Adjusts the DAS configuration to turn off secure admin, as if by
 * executing these commands:
 * <pre>
 * {@code

asadmin -s set configs.config.server-config.network-config.network-listeners.network-listener.admin-listener.protocol=admin-listener

asadmin -s delete-protocol sec-admin-listener
asadmin -s delete-protocol admin-http-redirect
asadmin -s delete-protocol pu-protocol
}
 * 
 * @author Tim Quinn
 */
@Service(name = "disable-secure-admin")
@PerLookup
@I18n("disable.secure.admin.command")
@ExecuteOn({RuntimeType.DAS,RuntimeType.INSTANCE})
@RestEndpoints({
    @RestEndpoint(configBean=Domain.class,
        opType=RestEndpoint.OpType.POST, 
        path="disable-secure-admin", 
        description="disable-secure-admin")
})
@AccessRequired(resource="domain/secure-admin", action="disable")
public class DisableSecureAdminCommand extends SecureAdminCommand {

    @Override
    protected String transactionErrorMessageKey() {
        return SecurityLoggerInfo.disablingSecureAdminError;
    }

    @Override
    Iterator<Work<TopLevelContext>> secureAdminSteps() {
        return reverseStepsIterator(secureAdminSteps);
    }

    @Override
    Iterator<Work<ConfigLevelContext>> perConfigSteps() {
        return reverseStepsIterator(perConfigSteps);
    }

    /**
     * Iterator which returns array elements from back to front.
     * @param <T>
     * @param steps
     * @return
     */
    private <T extends SecureAdminCommand.Context> Iterator<Work<T>> reverseStepsIterator(Step<T>[] steps) {
        return new Iterator<Work<T>> () {
            private Step<T>[] steps;
            private int nextSlot;

            @Override
            public boolean hasNext() {
                return nextSlot >= 0;
            }

            /**
             * Returns the disable work associated with the next step we should
             * process for disabling secure admin.
             */
            @Override
            public Work<T> next() {
                return steps[nextSlot--].disableWork();
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }

            Iterator<Work<T>> init(Step<T>[] steps) {
                this.steps = steps;
                nextSlot = this.steps.length - 1;
                return this;
            }

        }.init(steps);
    }
}
