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


package com.sun.enterprise.security.jmac.provider;

import javax.security.auth.message.MessageInfo;
import com.sun.xml.ws.api.message.Packet;

/**
 * 
 */
public interface PacketMessageInfo extends MessageInfo {

    public SOAPAuthParam getSOAPAuthParam();

    public Packet getRequestPacket();

    public Packet getResponsePacket();

    public void setRequestPacket(Packet p);

    public void setResponsePacket(Packet p);

}











