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


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.CommandResult;
import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraProperties;
import com.astra.enterprise.embeddable.AstraRuntime;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * This is main class for the uber jars viz., astra-embedded-all.jar and
 * astra-embedded-web.jar, to be able to do:
 * <p/>
 * <p/>java -jar astra-embedded-all.jar
 * <p/>java -jar astra-embedded-web.jar
 *
 * @author bhavanishankar@dev.java.net
 */
public class UberMain {

    Astra gf;

    public static void main(String... args) throws Exception {
        new UberMain().run();
    }

    public void run() throws Exception {
        addShutdownHook(); // handle Ctrt-C.

        AstraProperties gfProps =new AstraProperties();
        gfProps.setProperty("com.astra.enterprise.embeddable.autoDelete",
                System.getProperty("com.astra.enterprise.embeddable.autoDelete", "true"));

        gf = AstraRuntime.bootstrap().newGlassFish(gfProps);
        
        gf.start();

        CommandRunner cr = gf.getCommandRunner();

        while (true) {
            System.out.print("\n\nGlassFish $ ");
            String str = null;
            try {
                str = new BufferedReader(new InputStreamReader(System.in)).readLine();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (str != null && str.trim().length() != 0) {
                if ("exit".equalsIgnoreCase(str) || "quit".equalsIgnoreCase(str)) {
                    break;
                }
                String[] split = str.split(" ");
                String command = split[0].trim();
                String[] commandParams = null;
                if (split.length > 1) {
                    commandParams = new String[split.length - 1];
                    for (int i = 1; i < split.length; i++) {
                        commandParams[i - 1] = split[i].trim();
                    }
                }
                try {
                    CommandResult result = commandParams == null ?
                            cr.run(command) : cr.run(command, commandParams);
                    System.out.println("\n" + result.getOutput());
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }

        try {
            gf.stop();
            gf.dispose();
        } catch (Exception ex) {
        }
    }

    private void addShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(
                "Astra Shutdown Hook") {
            public void run() {
                try {
                    if (gf != null) {
                        gf.stop();
                        gf.dispose();
                    }
                } catch (Exception ex) {
                }
            }
        });
    }

}
