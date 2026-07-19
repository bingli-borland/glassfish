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


package com.sun.s1asdev.ejb.ejb30.ee.remote_sfsb;

import javax.ejb.Stateful;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
	
@Stateful
public class RemoteSfulEJB
	implements  RemoteSful {

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public String sayNamaste() {
	return "Remote Hello";
    }

}
