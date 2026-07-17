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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.oracle.javaee7.samples.batch.simple.batchlet;

import javax.inject.Inject;


@javax.inject.Named
public class SimpleBatchlet
    implements javax.batch.api.Batchlet {

    @Override
    public String process() throws Exception {
        return  "GREAT_SUCCESS";
    }
    
    @Override
    public void  stop() throws Exception {
    }
    
}
