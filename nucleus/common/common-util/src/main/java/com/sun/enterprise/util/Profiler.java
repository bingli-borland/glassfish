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


/*
 * Profiler.java
 *
 * Created on September 17, 2001, 12:42 PM
 */
package com.sun.enterprise.util;

/**
 * A easy-to-use class that wraps one global ProfilerImpl object.  Use it to begin
 * and end profiling in one 'profiling thread'.  I.e. use this object to get timing for
 * sub-operations.  Use separate ProfilerImpl objects to get timings for overlapping 
 * profile needs.
 *
 * <p> WARNING: Call reset at the end to avoid memory leaks. 
 *
 * @author  bnevins
 * @version 
 */
public class Profiler {

    private Profiler() {
    }

    /** Reset the global ProfilerImpl instance.
     **/
    public static void reset() {
        profiler.reset();
    }

    /** Start timing an item.
     **/
    public static void beginItem() {
        profiler.beginItem();
    }

    /** Start timing an item.
     * @param desc - Descriptive text for the item
     */
    public static void beginItem(String desc) {
        profiler.beginItem(desc);
    }

    /** Stop timing of the latest item
     */
    public static void endItem() {
        profiler.endItem();
    }

    /** return a String report of all the timings
     * @return  */
    public static String report() {
        return profiler.toString();
    }

    /**
     * Convenience method to avoid endItem() beginItem() bracketing
     * @param desc - Descriptive text for the item
     */
    public static void subItem(String desc) {
        endItem();
        beginItem(desc);
    }
    
    ////////////////////////////////////////////////////////////////////////////
    /**
     * @param notUsed  */
    public static void main(String[] notUsed) {
        try {
            profiler.beginItem("first item");
            Thread.sleep(3000);
            profiler.beginItem("second item here dude whoa yowser yowser");
            Thread.sleep(1500);
            profiler.endItem();
            profiler.endItem();
            System.out.println("" + profiler);
        } catch (Exception e) {
        }
    }
    static ProfilerImpl profiler = new ProfilerImpl();
}
