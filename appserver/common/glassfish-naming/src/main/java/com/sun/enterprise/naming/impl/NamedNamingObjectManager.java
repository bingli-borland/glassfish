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


package com.sun.enterprise.naming.impl;

import com.astra.enterprise.api.naming.AnLingXinNamingManager;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.naming.NamespacePrefixes;
import org.glassfish.hk2.api.ServiceHandle;
import org.glassfish.hk2.api.ServiceLocator;

import javax.naming.NamingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;

import static com.sun.enterprise.naming.util.LogFacade.logger;

/**
 * @author Mahesh Kannan
 */
public class NamedNamingObjectManager {

    private static final AtomicReference<ServiceLocator> habitatRef
            = new AtomicReference<ServiceLocator>();

    private static final Map<String, NamedNamingObjectProxy> proxies = new HashMap<String, NamedNamingObjectProxy>();

    private static final ReadWriteLock rwLock = new ReentrantReadWriteLock();

    public static void checkAndLoadProxies(ServiceLocator habitat)
            throws NamingException {
        if (NamedNamingObjectManager.habitatRef.get() != habitat) {
            if (habitat != null) {
                rwLock.writeLock().lock();
                try {
                    if (NamedNamingObjectManager.habitatRef.get() != habitat) {
                        NamedNamingObjectManager.habitatRef.set(habitat);
                        proxies.clear();
                    }
                } finally {
                    rwLock.writeLock().unlock();
                }
            }
        }
    }

    public static Object tryNamedProxies(String name)
            throws NamingException {

        NamedNamingObjectProxy proxy = getCachedProxy(name);
        if (proxy != null) {
            if (logger.isLoggable(Level.FINE)) {
                logger.logp(Level.FINE, "NamedNamingObjectManager", "tryNamedProxies",
                        "found cached proxy [{0}] for [{1}]", new Object[]{proxy, name});
            }
            return proxy.handle(name);
        }

//        for (Binding<?> b : getHabitat().getBindings(new NamingDescriptor())) {
//            for (String prefix : b.getDescriptor().getNames()) {
//                if (name.startsWith(prefix)) {
//                    proxy = (NamedNamingObjectProxy) b.getProvider().get();
//                    System.out.println("NamedNamingObjectManager.tryNamedProxies: found a proxy " + proxy + " for " + name);
//                    cacheProxy(prefix, proxy);
//                    return proxy.handle(name);
//                }
//            }
//        }
        
		for (ServiceHandle<?> inhabitant : getHabitat()
				.getAllServiceHandles(NamespacePrefixes.class)) {
		    List<String> prefixes = inhabitant.getActiveDescriptor().getMetadata().get(AnLingXinNamingManager.NAMESPACE_METADATA_KEY);
		    if (prefixes == null) continue;
		    
		    String prefix = null;
		    for (String candidate : prefixes) {
		        if (name.startsWith(candidate)) {
		            prefix = candidate;
		            break;
		        }
		    }
		    
			if (prefix != null) {
				proxy = (NamedNamingObjectProxy) inhabitant.getService();
				if (logger.isLoggable(Level.FINE)) {
					logger.logp(Level.FINE, "NamedNamingObjectManager",
							"tryNamedProxies",
							"found a new proxy [{0}] for [{1}]", new Object[] {
									proxy, name });
				}
				cacheProxy(prefix, proxy);
				return proxy.handle(name);
			}
		}

        return null;
    }

    private static ServiceLocator getHabitat() {
        return habitatRef.get();
    }

    private static NamedNamingObjectProxy getCachedProxy(String name) {
        rwLock.readLock().lock();
        try {
            Iterator it = proxies.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry pair = (Map.Entry)it.next();
                if(name.startsWith(pair.getKey().toString())) {
                    return (NamedNamingObjectProxy) pair.getValue();
                }
            }
        } finally {
            rwLock.readLock().unlock();
        }
        return null;
    }

    private static void cacheProxy(String prefix, NamedNamingObjectProxy proxy) {
        rwLock.writeLock().lock();
        try {
            proxies.put(prefix, proxy);
        } finally {
            rwLock.writeLock().unlock();
        }
    }

}
