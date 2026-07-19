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


package endpoint;

@javax.jws.HandlerChain(name="some name", file="myhandler.xml")
@javax.jws.WebService (serviceName="junkjunkjunk", endpointInterface="endpoint.SubtractNumbersPortType")
public class SubtractNumbersImpl implements SubtractNumbersPortType {
    
    public int subtractNumbers (int number1, int number2) {
System.out.println("I got n1 = " + number1 + " and n2 = " + number2);
        return number1 - number2;
    }
}
