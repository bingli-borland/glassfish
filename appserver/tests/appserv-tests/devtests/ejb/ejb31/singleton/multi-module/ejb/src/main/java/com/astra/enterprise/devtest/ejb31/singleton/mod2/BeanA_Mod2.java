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

import javax.ejb.Singleton;
import javax.ejb.EJB;
import javax.annotation.PostConstruct;

/**
 *
 * @author Mahesh Kannan
 */
@Singleton
public class BeanA_Mod2 {

    @EJB
    LocalInitTracker tracker;
    
    @PostConstruct
    public void afterInit() {
        tracker.add(this.getClass().getName());
    }
 
}
