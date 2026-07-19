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


package com.sun.enterprise.transaction.jts.iiop;

import java.io.File;
import java.util.Properties;
import java.util.logging.Logger;
import java.util.logging.Level;

import com.sun.jts.pi.InterceptorImpl;
import com.sun.jts.jta.TransactionManagerImpl;
import com.sun.jts.CosTransactions.Configuration;

import com.astra.enterprise.iiop.api.IIOPInterceptorFactory;
import com.astra.enterprise.iiop.api.AnLingXinORBHelper;
import org.glassfish.hk2.api.ServiceLocator;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;

import org.omg.IOP.Codec;
import org.omg.PortableInterceptor.ClientRequestInterceptor;
import org.omg.PortableInterceptor.ServerRequestInterceptor;
import org.omg.PortableInterceptor.ORBInitInfo;

/**
 *
 * @author mvatkina
 */
@Service(name="TransactionInterceptorFactory")
public class TransactionInterceptorFactory implements IIOPInterceptorFactory{

    private TransactionServerInterceptor tsi = null;
    private TransactionClientInterceptor tci = null;

    @Inject private ServiceLocator habitat;

    public ClientRequestInterceptor createClientRequestInterceptor(ORBInitInfo info, Codec codec) {
        if (tci == null) {
            tci = new TransactionClientInterceptor("TransactionClientInterceptor", 1, habitat);
        }

        return tci;
    }

    public ServerRequestInterceptor createServerRequestInterceptor(ORBInitInfo info, Codec codec) {
        if (tsi == null) {
            tsi = new TransactionServerInterceptor(2, habitat);
        }

        return tsi;
    }

}
