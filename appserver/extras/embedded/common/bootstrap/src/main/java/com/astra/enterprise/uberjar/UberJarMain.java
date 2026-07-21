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


package com.astra.enterprise.uberjar;

import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraRuntime;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Properties;
import java.util.logging.Logger;

import com.astra.enterprise.embeddable.AstraProperties;

/**
 *
 * This is a main class for 'java -jar astra-uber.jar'
 * 
 * @author bhavanishankar@dev.java.net
 */

public class UberJarMain {

    private static Logger logger = Logger.getLogger("embedded-astra");

    public static void main(String... args) throws Exception {
        new UberJarMain().start();
    }

    private void start() throws Exception {
        privilegedStart();
/*
        Properties props = new Properties();
        props.setProperty(Constants.PLATFORM_PROPERTY_KEY,
                System.getProperty(Constants.PLATFORM_PROPERTY_KEY, Constants.Platform.Felix.toString()));

        long startTime = System.currentTimeMillis();

        AstraRuntime gfr = AstraRuntime.bootstrap(
                props, getClass().getClassLoader());  // don't use thread context classloader, otherwise the META-INF/services will not be found.
        long timeTaken = System.currentTimeMillis() - startTime;

        logger.info("created gfr = " + gfr + ", timeTaken = " + timeTaken);

        startTime = System.currentTimeMillis();
        Astra gf = gfr.newGlassFish(props);
        timeTaken = System.currentTimeMillis() - startTime;
        System.out.println("created gf = " + gf + ", timeTaken = " + timeTaken);


        startTime = System.currentTimeMillis();
        gf.start();
        timeTaken = System.currentTimeMillis() - startTime;
        System.out.println("started gf, timeTaken = " + timeTaken);
*/

    }

    private void privilegedStart() throws Exception {
        AccessController.doPrivileged(new PrivilegedAction<Void>() {
            public Void run() {
                try {
                    Properties props = new Properties();
                    props.setProperty(BootstrapProperties.PLATFORM_PROPERTY_KEY,
                            System.getProperty(BootstrapProperties.PLATFORM_PROPERTY_KEY, BootstrapProperties.Platform.Felix.toString()));

                    long startTime = System.currentTimeMillis();

                    AstraRuntime gfr = AstraRuntime.bootstrap(
                            new BootstrapProperties(props), getClass().getClassLoader());  // don't use thread context classloader, otherwise the META-INF/services will not be found.
                    long timeTaken = System.currentTimeMillis() - startTime;

                    logger.info("created gfr = " + gfr + ", timeTaken = " + timeTaken);

                    startTime = System.currentTimeMillis();
                    Astra gf = gfr.newGlassFish(new AstraProperties(props));
                    timeTaken = System.currentTimeMillis() - startTime;
                    System.out.println("created gf = " + gf + ", timeTaken = " + timeTaken);


                    startTime = System.currentTimeMillis();
                    gf.start();
                    timeTaken = System.currentTimeMillis() - startTime;
                    System.out.println("started gf, timeTaken = " + timeTaken);

                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
                return null;
            }
        });
    }
}
