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


package gf;

import javax.ejb.EJB;
import javax.ejb.Stateless;



@Stateless
public class Invoker2 {
	  @EJB(name="java:module/env/DuplicateEntry",beanName="ejb/myslsb2")
	  private MySLSB mySLSB;

}
