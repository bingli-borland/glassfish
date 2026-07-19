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
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight.statistics.factory;

import com.astra.enterprise.flashlight.statistics.*;
import com.astra.enterprise.flashlight.statistics.impl.CounterImpl;

/**
 *
 * @author Harpreet Singh
 */
public class CounterFactory {
    

    public static Counter createCount (long... seed){
        Counter count; 
        if (seed.length == 0){
            count = new CounterImpl ();
        } else {
            count = new CounterImpl ();
            count.setCount(seed[0]);
        }
        count.setEnabled(true);
        return count;
    }
}
