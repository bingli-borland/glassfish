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


package com.astra.enterprise.admin.rest.resources;

import com.sun.enterprise.config.serverbeans.Domain;
import javax.ws.rs.core.Context;

import com.astra.enterprise.admin.rest.adapter.LocatorBridge;
import org.jvnet.hk2.config.Dom;

/**
 * This is the root class for the generated DomainResource
 * that bootstrap the dom tree with the domain object
 * and add a few sub resources like log viewer
 * or log-level setup which are not described as configbeans
 * but more external config or files (server.log or JDK logger setup
 *
 * @author ludo
 */
public class AnLingXinDomainResource extends TemplateRestResource {

    public AnLingXinDomainResource() {
        //moved init code in the setHabitat callback from Jersey, to get the correct habitat
        //otherwise we cannot used jersey injected values in a constructor (which does not have a param)
    }

    //called when jersey is injecting the habitat...
    @Context
    public void setBaseServiceLocator(LocatorBridge hab) {
        Dom dom1 = Dom.unwrap(hab.getRemoteLocator().<Domain>getService(Domain.class));
        childModel = dom1.document.getRoot().model;
        entity = dom1.document.getRoot();
    }
}
