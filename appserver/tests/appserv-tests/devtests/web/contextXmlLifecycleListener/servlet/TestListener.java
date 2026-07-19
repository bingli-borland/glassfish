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

import java.io.*;
import java.util.*;
import javax.servlet.*;
import org.apache.catalina.*;

public class TestListener implements LifecycleListener {

    private int debug;
    private String name;
    private Context context;

    /**
     * Acknowledge the occurrence of the specified event.
     *
     * @param event LifecycleEvent that has occurred
     */
    public void lifecycleEvent(LifecycleEvent event)
        throws LifecycleException {

        // Identify the context we are associated with
        try {
            context = (Context) event.getLifecycle();
        } catch (ClassCastException e) {
            System.out.println(e);
        }

        System.out.println(event+" "+event.getType()+" debug="+debug+" name="+name);

        context.getServletContext().setInitParameter("initParamName", "initParamValue");

        // Process the event that has occurred
        if (event.getType().equals(Lifecycle.START_EVENT)) {

        } else if (event.getType().equals(Lifecycle.STOP_EVENT)) {

        } else if (event.getType().equals(Lifecycle.INIT_EVENT)) {
            context.getServletContext().setInitParameter("initParamName", "initParamValue");
        }
    }

    /**
     * Return the debugging detail level for this component.
     */
    public int getDebug() {
        return (this.debug);
    }

    /**
     * Set the debugging detail level for this component.
     *
     * @param debug The new debugging detail level
     */
    public void setDebug(int debug) {
        this.debug = debug;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return (this.name);
    }

}
