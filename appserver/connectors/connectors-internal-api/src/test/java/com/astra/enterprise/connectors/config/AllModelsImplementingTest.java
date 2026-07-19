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


package com.astra.enterprise.connectors.config;

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Resource;
import com.sun.enterprise.config.serverbeans.Resources;

import org.glassfish.hk2.api.ServiceLocator;
import org.junit.Test;
import static org.junit.Assert.assertTrue;
import org.jvnet.hk2.config.ConfigModel;
import org.jvnet.hk2.config.Dom;

import java.util.List;
import java.util.logging.Logger;


/**
 * Test the Document allModelsImplementing API.
 */
public class AllModelsImplementingTest extends ConfigApiTest {

    public String getFileName() {
        return "DomainTest";
    }

    @Test
    public void checkResources() throws ClassNotFoundException {

        ServiceLocator habitat = getHabitat();
        Resources resources = habitat.<Domain>getService(Domain.class).getResources();
        Dom dom = Dom.unwrap(resources);
        List <ConfigModel> models = dom.document.getAllModelsImplementing(Resource.class);
        for (ConfigModel model : models) {
            Logger.getAnonymousLogger().fine(model.targetTypeName);
        }
        assertTrue(models.size()>0);

    }

}
