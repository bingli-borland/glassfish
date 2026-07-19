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


package com.astra.enterprise.ha.store.apt.generators;

import com.sun.mirror.type.PrimitiveType;
import com.sun.mirror.type.TypeMirror;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

/**
 * @author Mahesh Kannan
 */
public class AbstractGenerator {

    private int indent;

    private String space = "";

    protected Map<String, TypeMirror> types =
            new HashMap<String, TypeMirror>();

    protected Set<String> attrNames = new HashSet<String>();

    protected void increaseIndent() {
        indent++;
        space += "\t";
    }

    protected void decreaseIndent() {
        indent--;
        space = space.substring(1);
    }

    protected void println(String msg) {
        System.out.println(space + msg);
    }

    protected void print(String msg) {
        System.out.print(space + msg);
    }

    protected void println() {
        System.out.println(space);
    }

    protected void addAttribute(String attrName, TypeMirror decl) {
        attrNames.add(attrName);
        types.put(attrName, decl);
    }

    protected static String getWrapperType(TypeMirror type) {
        String result = type.toString();
        if (type instanceof PrimitiveType) {
            result = Character.toUpperCase(result.charAt(0)) + result.substring(1);
        }
        /*
        int index = result.lastIndexOf(' ');
        result = result.substring(0, index);

        if (type instanceof PrimitiveType) {
            result = Character.toUpperCase(result.charAt(0)) + result.substring(1);
        }

        int ltIndex = result.indexOf('<');

        return (ltIndex == -1) ? result : result.substring(0, ltIndex);
        */
        return result;
    }

}
