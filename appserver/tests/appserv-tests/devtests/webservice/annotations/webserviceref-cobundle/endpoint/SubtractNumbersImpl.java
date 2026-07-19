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

import service.SubtractNumbers;

/**
 * @author Rama Pulavarthi
 */
@javax.jws.WebService(targetNamespace = "http://endpoint/", portName = "SubtractNumbersPort",
        serviceName = "SubtractNumbersService", wsdlLocation = "WEB-INF/wsdl/SubtractNumbers.wsdl",
        endpointInterface = "service.SubtractNumbers")
public class SubtractNumbersImpl {

    public int subtractNumbers(int number1, int number2) {
        return number1 - number2;
    }
}
