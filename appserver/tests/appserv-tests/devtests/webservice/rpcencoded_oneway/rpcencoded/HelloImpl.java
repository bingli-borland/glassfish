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


package rpcencoded;

import java.rmi.Remote;
import java.rmi.RemoteException;

import javax.xml.rpc.server.ServiceLifecycle;


// Service Implementation Class - as outlined in JAX-RPC Specification

public class HelloImpl implements javax.servlet.SingleThreadModel, ServiceLifecycle {

    private boolean gotInit = false;
   
    public void init(Object o) {
        System.out.println("Got ServiceLifecycle::init call " + o);
        gotInit = true;
    }

    public void destroy() {
        System.out.println("Got ServiceLifecycle::destroy call");
    }

    public String hello(String s) throws RemoteException {
        return "Hello, " + s + "!";
    }

    public void helloOneWay(String s) throws RemoteException {
        System.out.println("Hello one way, " + s + "!");
    }
}
