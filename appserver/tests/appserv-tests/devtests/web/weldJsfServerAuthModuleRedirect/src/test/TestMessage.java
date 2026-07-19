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


package test;

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
//import javax.faces.bean.ManagedBean;
import javax.inject.Named;

@Named
@SessionScoped
//@ManagedBean
public class TestMessage implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String text = "Hello";

    public String getText() {
        System.out.println("text = " + text);
        return text;
    }
}
