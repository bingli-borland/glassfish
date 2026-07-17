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


package tests.cdi.servlet;

import javax.inject.Inject;
import javax.servlet.ServletContext;

//Simple TestBean to test CDI. 
public class TestBean
{
    @Inject
    ServletContext sc;
    
    public String m1(){
        System.out.println("**********SC = " + sc.getContextPath());
        return sc.getContextPath();
    }

}
