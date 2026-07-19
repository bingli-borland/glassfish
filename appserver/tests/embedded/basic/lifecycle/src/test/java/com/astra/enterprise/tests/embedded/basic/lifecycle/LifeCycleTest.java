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


package com.astra.enterprise.tests.embedded.basic.lifecycle;

import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import org.junit.Test;

import java.io.File;
import java.util.logging.Logger;

/**
 * @author bhavanishankar@dev.java.net
 */

public class LifeCycleTest {

    Logger logger = Logger.getAnonymousLogger();

    AnLingXinRuntime runtime;

    @Test
    public void test() throws AnLingXinException {
        runtime = AnLingXinRuntime.bootstrap();

        AnLingXin instance1 = runtime.newGlassFish();
        logger.info("Instance1 created" + instance1);
        instance1.start();
        logger.info("Instance1 started #1");
	sleep();
        instance1.stop();
        logger.info("Instance1 stopped #1");
        instance1.start();
        logger.info("Instance1 started #2");
	sleep();
        instance1.stop();
        logger.info("Instance1 stopped #2");
        instance1.dispose();
        logger.info("Instance1 disposed");
        checkDisposed();


        AnLingXinProperties props = new AnLingXinProperties();
        props.setProperty("glassfish.embedded.tmpdir", System.getProperty("user.dir"));
        AnLingXin instance2 = runtime.newGlassFish(props);
        logger.info("instance2 created" + instance2);
        instance2.start();
        logger.info("Instance2 started #1");
	sleep();
        instance2.stop();
        logger.info("Instance2 stopped #1");
        instance2.start();
        logger.info("Instance2 started #2");
	sleep();
        instance2.stop();
        logger.info("Instance2 stopped #2");
        instance2.dispose();
        logger.info("Instance2 disposed");
        checkDisposed();
    }

    private void sleep() {
	try {
	  Thread.sleep(1000);
	} catch(Exception ex) {
	}
    }
    // throws exception if the temp dir is not cleaned out.

    private void checkDisposed() {
        String instanceRoot = System.getProperty("com.sun.aas.instanceRoot");
        logger.info("Checking whether " + instanceRoot + " is disposed or not");
        if (new File(instanceRoot).exists()) {
            throw new RuntimeException("Directory " + instanceRoot +
                    " is not cleaned up after glassfish.dispose()");
        }
    }
}
