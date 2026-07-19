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


package test.beans.nonmock;

import javax.enterprise.inject.Produces;

import test.beans.TestBeanInterface;
import test.beans.artifacts.AnotherQualifier;

public class AnotherQualifierProducer {
    @Produces @AnotherQualifier
    protected TestBeanInterface getTestBeanWithAnotherQualifier() {
        return new TestBeanForAnotherQualifier();
    }

}
