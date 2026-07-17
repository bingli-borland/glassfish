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


package com.astra.enterprise.admin.amx.util;

/**
Reads a line, outputting an optional prompt first.
 */
public interface LineReader
{
    /**
    Reads a line, outputting an optional prompt first.  If the prompt is null
    then no prompt is printed.
     */
    public String readLine(String prompt) throws java.io.IOException;

}

