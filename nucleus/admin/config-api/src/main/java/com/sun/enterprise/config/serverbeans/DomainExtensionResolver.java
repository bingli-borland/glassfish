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


package com.sun.enterprise.config.serverbeans;

import javax.inject.Inject;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.config.support.CrudResolver;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfigBeanProxy;

/**
 * Resolver for an DomainExtension type. The type instance is accessed as a 
 * DomainExtension from the Domain.
 *
 * @author tmueller
 */
@Service
public class DomainExtensionResolver implements CrudResolver {

    @Inject
    Domain domain;

    @Override
    public <T extends ConfigBeanProxy> T resolve(AdminCommandContext context, final Class<T> type) {       
        return type.cast(domain.getExtensionByType((Class<DomainExtension>)type));
    }
}
