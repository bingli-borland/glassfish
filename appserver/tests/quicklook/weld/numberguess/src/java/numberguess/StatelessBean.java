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


package numberguess;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class StatelessBean implements StatelessLocal {

    @EJB 
	private SingletonBean singleton;
    

    @PostConstruct
	public void init() {
    	System.out.println("In StatelessBean::init()");
    	System.out.println("singleton = " + singleton);
    }

    public void hello() {
    	System.out.println("In StatelessBean::hello()");
    }

    @PreDestroy
	public void destroy() {
    	System.out.println("In StatelessBean::destroy()");
    }

    

}
