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


package com.astra.enterprise.ejb.spi;

import org.jvnet.hk2.annotations.Contract;

import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Contract interface for registering EjbContainerInterceptor to 
 * the Ejb Container. It can be inherited by anyone who want to 
 * extend the Ejb Container.
 *
 * @author Jeremy_Lv
 *
 */
@Contract
public interface EjbContainerInterceptor {
	
	/**
	 * User can set some useful informations before 
	 * invoking the EJB application
	 * @param ejbDesc
	 */
	public void preInvoke(EjbDescriptor ejbDesc);
	
	/**
	 * User can set some useful informations after 
	 * invoking the EJB application
	 * @param ejbDesc
	 */
	public void postInvoke(EjbDescriptor ejbDesc);
}
