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

package com.astra.enterprise.concurrent.admingui;

import com.astra.enterprise.api.admingui.ConsoleProvider;
import org.jvnet.hk2.annotations.Service;
import java.net.URL;

/**
 *
 * @author anilam
 */

@Service
public class ConcurrentConsolePlugin implements ConsoleProvider {

/**
 *  <p> Returns the URL of the Integration Point configuration file
 *	console-config.xml </p>
 *
 *  @return URL of configration file.
 */
    public URL getConfiguration(){ 
            return null;
    }
}

