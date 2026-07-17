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


package com.acme;

import javax.ejb.*;

@TransactionAttribute(TransactionAttributeType.SUPPORTS)
public class Super {

       @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
       public void hello3() {}

       public void hello4() {}

}
