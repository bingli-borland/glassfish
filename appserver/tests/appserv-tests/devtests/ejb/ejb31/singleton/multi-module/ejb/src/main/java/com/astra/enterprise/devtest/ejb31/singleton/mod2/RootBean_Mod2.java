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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.devtest.ejb31.singleton.multimodule.mod2;

import com.astra.enterprise.devtest.ejb31.singleton.multimodule.servlet.RemoteInitTracker;
import com.astra.enterprise.devtest.ejb31.singleton.multimodule.servlet.LocalInitTracker;

import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.ejb.EJB;
import javax.annotation.PostConstruct;

/**
 *
 * @author Mahesh Kannan
 */
@Singleton
@Startup
@DependsOn({"ejb-ejb31-singleton-multimodule-ejb1.jar#RootBean_Mod1",
        "BeanA_Mod2"})
public class RootBean_Mod2 {

    @EJB
    LocalInitTracker tracker;

    @PostConstruct
    public void afterInit() {
        tracker.add(this.getClass().getName());
    }
 
}
