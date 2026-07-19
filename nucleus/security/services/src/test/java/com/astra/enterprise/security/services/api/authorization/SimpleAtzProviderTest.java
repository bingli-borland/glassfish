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


package com.astra.enterprise.security.services.api.authorization;


import com.astra.enterprise.security.services.impl.authorization.*;
import java.net.URI;

import javax.security.auth.Subject;
import com.astra.enterprise.security.common.PrincipalImpl;
import com.astra.enterprise.security.services.api.common.Attributes;
import com.astra.enterprise.security.services.api.context.SecurityContextService;
import com.astra.enterprise.security.services.impl.authorization.AuthorizationServiceImpl;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.jvnet.hk2.testing.junit.HK2Runner;

import com.astra.enterprise.security.services.spi.authorization.AuthorizationProvider;

public class SimpleAtzProviderTest extends HK2Runner {
    
    private AuthorizationProvider simpleAtzPrv = null;
    private SecurityContextService contextService = null;
    
    
    @Before
    public void before() {
        super.before();
        
        String pf = System.getProperty("java.security.policy");
        System.out.println("policy file = " + pf);
        String bd = System.getProperty("build.dir");
        System.out.println("build dir = " + bd);

        String apsd = System.getProperty("appserver_dir");
        System.out.println("appserver dir = " + apsd);

        String local = System.getProperty("localRepository");
        System.out.println("local repository dir = " + local);

        simpleAtzPrv = testLocator.getService(AuthorizationProvider.class, "simpleAuthorization");
        contextService = testLocator.getService(SecurityContextService.class);

        Assert.assertNotNull(simpleAtzPrv);
        Assert.assertNotNull(contextService);
        
        contextService.getEnvironmentAttributes().addAttribute(
                AuthorizationAdminConstants.ISDAS_ATTRIBUTE, "true", true);
    }
    
    @Test
    public void testService() throws Exception {
        final AuthorizationService authorizationService = new AuthorizationServiceImpl();
        Assert.assertNotNull(simpleAtzPrv);
        final AzEnvironment env = new AzEnvironmentImpl();
        final Attributes attrs = contextService.getEnvironmentAttributes();
        for (String attrName : attrs.getAttributeNames()) {
            env.addAttribute(attrName, attrs.getAttributeValue(attrName), true);
        }
        AzSubject azS = authorizationService.makeAzSubject(adminSubject());
        AzResult rt = simpleAtzPrv.getAuthorizationDecision(
                azS,
                authorizationService.makeAzResource(URI.create("admin://some/path")),
                authorizationService.makeAzAction("read"),
                env,
                null
              );
        
        AzResult.Decision ds = rt.getDecision();
        
        Assert.assertEquals(AzResult.Decision.PERMIT, ds);

    }
    
    private Subject adminSubject() {
        final Subject result = new Subject();
        result.getPrincipals().add(new PrincipalImpl("asadmin"));
        return result;
    }
}
