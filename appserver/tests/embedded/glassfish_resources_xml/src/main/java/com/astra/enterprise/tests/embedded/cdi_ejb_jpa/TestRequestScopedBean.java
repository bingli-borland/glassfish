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


package com.astra.enterprise.tests.embedded.cdi_ejb_jpa;

//Simple RequestScoped TestBean to test CDI. 
//This bean implements Serializable as it needs to be placed into a Stateful Bean
@javax.enterprise.context.RequestScoped
public class TestRequestScopedBean
{}
