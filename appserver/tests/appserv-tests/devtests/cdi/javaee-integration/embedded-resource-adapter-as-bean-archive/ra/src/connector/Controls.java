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


package connector;

/**
 * 
 * @author Qingqing Ouyang
 */
public class Controls {
    public static Object readyLock = new Object();
    public static int expectedResults;
    public static boolean done = false;
}
