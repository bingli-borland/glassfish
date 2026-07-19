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


package test.beans.mock;


import javax.enterprise.inject.Produces;
import javax.enterprise.inject.Specializes;

import test.beans.TestBeanInterface;
import test.beans.nonmock.AnotherQualifierProducer;
import test.beans.nonmock.TestBeanForAnotherQualifier;

public class MockAnotherQualifierProducer extends AnotherQualifierProducer{
    @Produces @Specializes
    //We don't specify AnotherQualifier here. It is inherited from 
    //AnotherQualifierProducer.getTestBeanWithAnotherQualifier
    //because of the @Specializes annotation
    protected TestBeanInterface getTestBeanWithAnotherQualifier() {
        return new MockTestBeanForAnotherQualifier();
    }

}
