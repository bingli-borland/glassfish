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


package com.sun.s1as.devtests.ejb.generics;

import java.util.*;
import javax.ejb.*;

@Stateless
public class TypeVariableBean<T> {
    public String hello(String s) {
        return "Hello from TypeVariableBean.hello(String)";
    }

    public String hello(T t) {
        return "Hello from TypeVariableBean.hello(T)";
    }

//    public String hello(Object o) {  not allowed, conflict with hello(T)

    @Override
    public String toString() {
        return "TypeVariableBean<T>: " + super.toString();
    }

}
