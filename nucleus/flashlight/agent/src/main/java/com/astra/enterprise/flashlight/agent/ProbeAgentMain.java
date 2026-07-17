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


package com.astra.enterprise.flashlight.agent;

import java.lang.instrument.Instrumentation;

/**
 * @author Mahesh Kannan
 * @author Byron Nevins
 * Created: May 30, 2008
 */

public class ProbeAgentMain {

    public static void agentmain(String agentArgs, Instrumentation inst) {
        instrumentation = inst;
    }
    public static void premain(String agentArgs, Instrumentation inst) {
        instrumentation = inst;
    }
    public static Instrumentation getInstrumentation() {
        return instrumentation;
    }
    private static Instrumentation instrumentation;
}

