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


package com.astra.enterprise.tests.ejb.sample;

import javax.ejb.Singleton;
import javax.ejb.Startup; 
import javax.annotation.PreDestroy;
import javax.annotation.PostConstruct;

/**
 * @author Marina Vatkina
 */
@Singleton 
@Startup
public class SingletonBean {

    @javax.annotation.Resource(name="jdbc/__default") javax.sql.DataSource ds;

    @PostConstruct
    private void init() {
	System.out.println("ds = " + ds);
    }

    public String foo() {

        return "called";
    }

    @PreDestroy
    public void destroy() {
        System.out.println("SingletonBean :: In PreDestroy()");
    }
}
