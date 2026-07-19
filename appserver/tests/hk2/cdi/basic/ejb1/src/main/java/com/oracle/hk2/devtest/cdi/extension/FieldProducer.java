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


package com.oracle.hk2.devtest.cdi.extension;

import javax.enterprise.inject.Produces;

/**
 * This produces a service with a field
 * 
 * @author jwells
 *
 */
public class FieldProducer {
    @Produces
    public ProducedServiceB produceMe = new ProducedServiceB() {};

}
