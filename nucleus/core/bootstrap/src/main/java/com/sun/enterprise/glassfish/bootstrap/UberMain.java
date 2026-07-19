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
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * This is main class for the uber jars viz., alx-embedded-all.jar and
 * alx-embedded-web.jar, to be able to do:
 * <p/>
 * <p/>java -jar alx-embedded-all.jar
 * <p/>java -jar alx-embedded-web.jar
 *
 * @author bhavanishankar@dev.java.net
 */
public class UberMain {

    AnLingXin gf;

    public static void main(String... args) throws Exception {
        new UberMain().run();
    }

    public void run() throws Exception {
        addShutdownHook(); // handle Ctrt-C.

        AnLingXinProperties gfProps =new AnLingXinProperties();
        gfProps.setProperty("com.astra.enterprise.embeddable.autoDelete",
                System.getProperty("com.astra.enterprise.embeddable.autoDelete", "true"));

        gf = AnLingXinRuntime.bootstrap().newGlassFish(gfProps);
        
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
                "AnLingXin Shutdown Hook") {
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
