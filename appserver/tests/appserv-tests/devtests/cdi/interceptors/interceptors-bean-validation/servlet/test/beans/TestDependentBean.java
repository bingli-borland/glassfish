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


package test.beans;


import javax.inject.Inject;


public class TestDependentBean {

    @Inject TestBean bean;


    public TestBean getTestBean() {
        return bean;
    }

}
