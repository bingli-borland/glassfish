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
import com.astra.enterprise.flashlight.statistics.impl.AverageImpl;
import com.astra.enterprise.flashlight.statistics.Average;
/**
 * 
 * @author hsingh
 */
public class AverageFactory {
    
    public static Average createAverage (){
        Average average = new AverageImpl ();
        return average;
    }
 
}
