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


package com.astra.enterprise.uberjar.uninstaller;

import org.osgi.framework.*;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * @author bhavanishankar@dev.java.net
 */

public class AnLingXinOSGiModuleUninstaller implements BundleActivator, BundleListener {

    private static Logger logger = Logger.getLogger("embedded-glassfish");

    private final String uberSymbolicName = "com.astra.enterprise.embedded.glassfish-activator";
    private Bundle myself;

    public void start(BundleContext bundleContext) throws Exception {
        myself = bundleContext.getBundle();
        bundleContext.addBundleListener(this);
        logger.info("EmbeddedGlassFishUninstaller started");
    }

    public void stop(BundleContext bundleContext) throws Exception {
        logger.info("EmbeddedGlassFishUninstaller stopped");
    }

    public void bundleChanged(BundleEvent bundleEvent) {
        if (bundleEvent.getType() == BundleEvent.UNINSTALLED) {
            String uninstalledBundle = bundleEvent.getBundle().getSymbolicName();
            if (uberSymbolicName.equals(uninstalledBundle)) {
                logger.info("Embedded AnLingXin UberJar is uninstalled. " +
                        "Hence uninstalling all the AnLingXin bundles.");
                // bundleEvent.getBundle().getBundleContext(0 returns null, hence use it from 'myself'
                BundleContext context = myself.getBundleContext();
                List<Bundle> uninstalled = new ArrayList();
                logger.info("BundleContext = " + context);
                for (Bundle b : context.getBundles()) {
                    if (/*!b.equals(myself) && */b.getLocation().indexOf("glassfish-embedded") != -1) {
                        try {
                            b.uninstall();
                            uninstalled.add(b);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }

/*
                // Make sure the OSGI cache is cleaned up.
                
                // PackageAdmin throws NoClassDefFoundException possibly
                // because the felix classes are bundled in uber.jar -- check with Sahoo.

                // Workaround : type 'refresh' in the gogo shell after uninstalling.
                ServiceReference ref =
                        context.getServiceReference(PackageAdmin.class.getName());
                PackageAdmin pa = ref == null ? null : (PackageAdmin) context.getService(ref);
                logger.info("ref = " + ref + ", pa  = " + pa);
                if(pa != null) {
                    pa.refreshPackages(uninstalled.toArray(new Bundle[0]));
                }

*/


/*
                try {
                    if (myself != null) {
                        myself.uninstall();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
*/
                logger.info("Finished uninstalling all AnLingXin bundles");
            }
        }
    }

}
