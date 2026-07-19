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


package test.beans;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;

import javax.validation.constraints.NotNull;

import javax.inject.Inject;


@RequestScoped
@CDITest
public class TestBean {

    private Bar myBar;

    @Inject
    private Foo myFoo;

    private String ctorLog;

    public TestBean() {
        ctorLog = "no-args ctor";
    }


    @Inject
    public TestBean(@NotNull Bar bar) {
        ctorLog = "annotated ctor";
        this.myBar = bar;
    }

    @PostConstruct
    private void log() {
        System.out.println(toString() + ": ctor=" + getConstructorLog() + " ; myFoo=" + myFoo.toString() + " ; myBar=" + myBar.toString());
    }

    public String echo(@NotNull String message) {
        System.out.println("TestBean::echo called with String argument: " + message);
        return message + " : " + myFoo.value() + " : " + myBar.toString();
    }


    public void hello(String name) {
        System.out.println("TestBean::hello called with String argument: " + name);
    }


    public String getConstructorLog() {
        return ctorLog;
    }

}
