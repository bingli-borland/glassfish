/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package gf;

import javax.annotation.Resource;
import javax.ejb.Stateless;



@Stateless
public class Invoker3 {

	  @Resource(name="java:module/env/DupResourceRef",lookup="jdbc/__default") 
	  private javax.sql.DataSource customerAppDB;
	  
}
