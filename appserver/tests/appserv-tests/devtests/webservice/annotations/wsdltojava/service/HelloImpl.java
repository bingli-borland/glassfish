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
 * %W% %E%
 */

package service;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Service Implementation Class - as outlined in JAX-RPC Specification

import javax.jws.WebService;

@javax.jws.WebService(
    serviceName="HttpTestService",
    endpointInterface="service.Hello",
    portName="HelloPort",
    targetNamespace="http://httptestservice.org/wsdl",
    wsdlLocation="WEB-INF/wsdl/HttpTestService.wsdl"
)
public class HelloImpl implements Hello {

    public HelloResponse hello(HelloRequest req) {
        System.out.println("Hello, " + req.getString() + "!");
	HelloResponse resp = new HelloResponse();
	resp.setString("Hello, " + req.getString() + "!");
        return resp;
    }

    public void helloOneWay(HelloOneWay req) {
        System.out.println("Hello OneWay, " + req.getString() + "!");
    }
}
