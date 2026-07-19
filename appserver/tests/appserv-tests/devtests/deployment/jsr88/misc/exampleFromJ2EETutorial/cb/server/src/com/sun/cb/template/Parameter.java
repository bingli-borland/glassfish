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


package template;
public class Parameter {

    private String name;
    private boolean isDirect;
    private String value;

    public Parameter(String name,  String value, boolean isDirect) {
        this.name = name;
        this.isDirect = isDirect;
        this.value = value;
    }

    public String getName() {
        return name;
    } 

    public boolean isDirect() {
        return isDirect;
    }

    public String getValue() {
        return value;
    }
}
