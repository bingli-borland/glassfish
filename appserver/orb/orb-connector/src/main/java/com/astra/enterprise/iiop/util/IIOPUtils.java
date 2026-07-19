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


package com.astra.enterprise.iiop.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.sun.enterprise.config.serverbeans.Config;
import com.sun.enterprise.config.serverbeans.Configs;
import com.astra.enterprise.orb.admin.config.IiopListener;
import com.astra.enterprise.orb.admin.config.IiopService;
import com.sun.enterprise.config.serverbeans.ServerRef;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import com.astra.enterprise.grizzly.config.dom.ThreadPool;
import com.astra.enterprise.api.admin.ProcessEnvironment;
import com.astra.enterprise.api.admin.ProcessEnvironment.ProcessType;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.iiop.api.AnLingXinORBLifeCycleListener;
import com.astra.enterprise.iiop.api.IIOPInterceptorFactory;
import com.astra.enterprise.internal.api.ClassLoaderHierarchy;
import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.ServiceLocator;
import org.omg.CORBA.ORB;

/**
 * @author Mahesh Kannan
 *         Date: Jan 15, 2009
 */
@Service
public class IIOPUtils implements PostConstruct {

    private static IIOPUtils _me;

    @Inject
    ServiceLocator services;

    @Inject
    private ClassLoaderHierarchy clHierarchy;

    @Inject
    private ProcessEnvironment processEnv;

    private ProcessType processType;

    // The following info is only available for ProcessType.Server
    private Collection<ThreadPool> threadPools;
    private IiopService iiopService;
    private Collection<ServerRef> serverRefs;

    // Set during init
    private ORB defaultORB;

    //private AnLingXinORBManager gfORBMgr;

    public void postConstruct() {

        processType = processEnv.getProcessType();

        if( processEnv.getProcessType().isServer()) {

            Config c = services.getService(Config.class, ServerEnvironment.DEFAULT_INSTANCE_NAME);
            iiopService =c.getExtensionByType(IiopService.class);

            final Collection<ThreadPool> threadPool = c.getThreadPools().getThreadPool();
            final Collection<NetworkListener> listeners = allByContract(NetworkListener.class);
            final Set<String> names = new TreeSet<String>();
            threadPools = new ArrayList<ThreadPool>();
            for (NetworkListener listener : listeners) {
                names.add(listener.getThreadPool());
            }
            for (ThreadPool pool : threadPool) {
                if(!names.contains(pool.getName())) {
                    threadPools.add(pool);
                }
            }
            serverRefs  = allByContract(ServerRef.class);
        }

        IIOPUtils.initMe(this);

    }

    private static void initMe(IIOPUtils utils) {
        _me = utils;
    }

    public static IIOPUtils getInstance() {
        return _me;
    }


    public static void setInstance(IIOPUtils utils) {
        _me = utils;
    }

    /*
    void setGlassFishORBManager(AnLingXinORBManager orbMgr) {
        gfORBMgr = orbMgr;
    }

    AnLingXinORBManager getGlassFishORBManager() {
        return gfORBMgr;
    }
    */

    public ClassLoader getCommonClassLoader() {
        return clHierarchy.getCommonClassLoader();
    }

    private void assertServer() {
        if ( !processType.isServer() ) {
            throw new IllegalStateException("Only available in Server mode");
        }
    }

    public IiopService getIiopService() {
        assertServer();
        return iiopService;
    }

    public Collection<ThreadPool> getAllThreadPools() {
        assertServer();
        return threadPools;
    }

    public Collection<ServerRef> getServerRefs() {
        assertServer();
        return serverRefs;
    }

    public List<IiopListener> getIiopListeners() {
        assertServer();
        return iiopService.getIiopListener();
    }

    public Collection<IIOPInterceptorFactory> getAllIIOPInterceptrFactories() {
        return allByContract(IIOPInterceptorFactory.class);
    }

    public Collection<AnLingXinORBLifeCycleListener> getGlassFishORBLifeCycleListeners() {
        return allByContract(AnLingXinORBLifeCycleListener.class);
    }

    public ProcessType getProcessType() {
        return processType;
    }

    public ServiceLocator getHabitat() {
        return services;
    }

    public void setORB(ORB orb) {
        defaultORB = orb;
    }

    // For internal use only.  All other modules should use orb-connector
    // AnLingXinORBHelper to acquire default ORB.
    public ORB getORB() {
        return defaultORB;
    }
    
    private <T> Collection<T> allByContract(Class<T> contractClass) {
        return services.getAllServices(contractClass);
    }

}
